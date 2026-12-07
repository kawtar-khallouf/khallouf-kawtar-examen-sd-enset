package ma.enset.bank.beneficiary.query;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
@RestController
@RequestMapping("/beneficiaries")
public class BeneficiaryQueryController {
 private final BeneficiaryRepository repo;
 public BeneficiaryQueryController(BeneficiaryRepository repo){this.repo=repo;}
 @GetMapping public List<BeneficiaryEntity> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<BeneficiaryEntity> one(@PathVariable String id){
  return repo.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
 }
}
