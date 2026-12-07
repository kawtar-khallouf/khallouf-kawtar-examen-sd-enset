package ma.enset.bank.chat;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.client.RestClient;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.node.*;
import java.util.*;
import java.util.regex.*;

@RestController
@RequestMapping("/chat")
public class ChatController {
 private final RestClient client=RestClient.create();
 private final ObjectMapper mapper=new ObjectMapper();
 @Value("${mcp.url}") private String mcpUrl;
 @Value("${chat.llm.enabled:false}") private boolean useLlm;
 @Value("${ollama.url}") private String ollamaUrl;
 @Value("${ollama.model}") private String ollamaModel;
 public record ChatRequest(String message){}
 @PostMapping public Map<String,Object> chat(@RequestBody ChatRequest req){
  String question=req.message()==null?"":req.message().trim();
  if(question.isBlank())return Map.of("answer","Écris une question.","mode","demo");
  String lower=question.toLowerCase(Locale.ROOT);
  String tool=lower.contains("bénéfic")||lower.contains("benefic")?"list_beneficiaries":"list_transfers";
  String id=extractUuid(question);
  if(id!=null)tool=tool.equals("list_beneficiaries")?"beneficiary_details":"transfer_details";
  try {
   String payload=mcpCall(tool,id);
   if(useLlm){
    try {return Map.of("answer",ollamaAnswer(question,payload),"tool",tool,"mode","ollama+mcp");}
    catch(Exception ignored){}
   }
   return Map.of("answer","Données obtenues via MCP ("+tool+") : "+payload,
       "tool",tool,"mode","mcp-demonstration");
  } catch(Exception e) {return Map.of("answer","MCP indisponible : "+e.getMessage(),"mode","error");}
 }
 private String extractUuid(String text){
  Matcher m=Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}").matcher(text);
  return m.find()?m.group():null;
 }
 private String mcpCall(String tool,String id)throws Exception {
  ObjectNode rpc=mapper.createObjectNode();rpc.put("jsonrpc","2.0");rpc.put("id",1);rpc.put("method","tools/call");
  ObjectNode params=rpc.putObject("params");params.put("name",tool);
  ObjectNode args=params.putObject("arguments");if(id!=null)args.put("id",id);
  String response=client.post().uri(mcpUrl).contentType(MediaType.APPLICATION_JSON)
       .accept(MediaType.APPLICATION_JSON, MediaType.TEXT_EVENT_STREAM).header("MCP-Protocol-Version","2025-03-26")
       .body(rpc.toString()).retrieve().body(String.class);
  String json=response;
  if (!response.stripLeading().startsWith("{")) {
    for (String line : response.split("\\R")) {
      if (line.startsWith("data:")) {
        String candidate=line.substring(5).trim();
        if (candidate.startsWith("{")) { json=candidate; break; }
      }
    }
  }
  JsonNode parsed=mapper.readTree(json);
  if(parsed.has("error"))throw new IllegalStateException(parsed.get("error").toString());
  return parsed.path("result").path("content").toString();
 }
 private String ollamaAnswer(String question,String context)throws Exception {
  ObjectNode prompt=mapper.createObjectNode();prompt.put("model",ollamaModel);prompt.put("stream",false);
  prompt.put("prompt","Réponds en français uniquement sur ces données bancaires de démonstration, n'invente pas : "+context+"\nQuestion : "+question);
  String result=client.post().uri(ollamaUrl).contentType(MediaType.APPLICATION_JSON)
      .body(prompt.toString()).retrieve().body(String.class);
  return mapper.readTree(result).path("response").asText();
 }
}
