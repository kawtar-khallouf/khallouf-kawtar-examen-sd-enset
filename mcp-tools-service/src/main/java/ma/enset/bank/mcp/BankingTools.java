package ma.enset.bank.mcp;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
@Component
public class BankingTools {
 private final RestClient client=RestClient.create();
 @Value("${beneficiary.query.url}") private String beneficiaryUrl;
 @Value("${transfer.query.url}") private String transferUrl;
 @McpTool(name="list_beneficiaries",description="Retourner la liste des bénéficiaires bancaires")
 public String beneficiaries(){return get(beneficiaryUrl+"/beneficiaries");}
 @McpTool(name="list_transfers",description="Retourner la liste des virements bancaires")
 public String transfers(){return get(transferUrl+"/transfers");}
 @McpTool(name="beneficiary_details",description="Afficher un bénéficiaire selon son identifiant")
 public String beneficiaryDetails(@McpToolParam(description="Identifiant UUID",required=true) String id){
  return get(beneficiaryUrl+"/beneficiaries/"+id);
 }
 @McpTool(name="transfer_details",description="Afficher un virement selon son identifiant")
 public String transferDetails(@McpToolParam(description="Identifiant UUID",required=true) String id){
  return get(transferUrl+"/transfers/"+id);
 }
 private String get(String url){
  try {return client.get().uri(url).retrieve().body(String.class);}
  catch(Exception e){return "Service métier indisponible: "+e.getMessage();}
 }
}
