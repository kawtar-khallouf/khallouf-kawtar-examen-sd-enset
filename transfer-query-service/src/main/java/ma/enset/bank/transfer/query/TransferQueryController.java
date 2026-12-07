package ma.enset.bank.transfer.query;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
@RestController
@RequestMapping("/transfers")
public class TransferQueryController {
 private final TransferRepository repo;
 public TransferQueryController(TransferRepository repo){this.repo=repo;}
 @GetMapping public List<TransferEntity> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<TransferEntity> one(@PathVariable String id){
  return repo.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
 }
 @GetMapping("/beneficiary/{id}") public List<TransferEntity> forBeneficiary(@PathVariable String id){return repo.findByBeneficiaryId(id);}
}
