package ma.enset.bank.beneficiary.command;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler({IllegalArgumentException.class, MethodArgumentNotValidException.class})
 public ResponseEntity<Map<String,String>> badRequest(Exception e) {
  return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()==null?"Requête invalide":e.getMessage()));
 }
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String,String>> failure(Exception e) {
  Throwable root=e; while(root.getCause()!=null)root=root.getCause();
  if(root instanceof IllegalArgumentException) return ResponseEntity.badRequest().body(Map.of("error",root.getMessage()));
  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error","Échec de commande: "+root.getMessage()));
 }
}
