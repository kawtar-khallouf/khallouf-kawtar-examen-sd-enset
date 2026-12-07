package ma.enset.bank.transfer.command;
import ma.enset.bank.contracts.TransferStatus;
import ma.enset.bank.contracts.TransferType;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/transfers")
public class TransferCommandController {
 private final CommandGateway gateway;
 public TransferCommandController(CommandGateway gateway){this.gateway=gateway;}
 public record CreateRequest(@NotBlank String beneficiaryId,@NotBlank String sourceRib,
   @NotNull BigDecimal amount,String description,@NotNull TransferType type){}
 public record StatusRequest(@NotNull TransferStatus status){}
 @PostMapping public ResponseEntity<Map<String,String>> create(@Valid @RequestBody CreateRequest r){
  String id=UUID.randomUUID().toString();
  gateway.sendAndWait(new CreateTransferCommand(id,r.beneficiaryId(),r.sourceRib(),r.amount(),r.description(),r.type()));
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id",id,"status","PENDING"));
 }
 @PatchMapping("/{id}/status") public Map<String,String> change(@PathVariable String id,@Valid @RequestBody StatusRequest r){
  gateway.sendAndWait(new ChangeTransferStatusCommand(id,r.status()));
  return Map.of("id",id,"status",r.status().name());
 }
}
