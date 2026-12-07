package ma.enset.bank.beneficiary.command;
import ma.enset.bank.contracts.PersonType;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/beneficiaries")
public class BeneficiaryCommandController {
  private final CommandGateway gateway;
  public BeneficiaryCommandController(CommandGateway gateway){this.gateway=gateway;}
  public record CreateRequest(@NotBlank String nom,@NotBlank String prenom,@NotBlank String rib,@NotNull PersonType type){}
  @PostMapping public ResponseEntity<Map<String,String>> create(@Valid @RequestBody CreateRequest request){
    String id=UUID.randomUUID().toString();
    gateway.sendAndWait(new CreateBeneficiaryCommand(id,request.nom(),request.prenom(),request.rib(),request.type()));
    return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id",id,"message","Bénéficiaire créé"));
  }
}
