package ma.enset.bank.beneficiary.query;
import ma.enset.bank.contracts.BeneficiaryCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Component;
@Component
@ProcessingGroup("beneficiary-projection")
public class BeneficiaryProjection {
 private final BeneficiaryRepository repo;
 public BeneficiaryProjection(BeneficiaryRepository repo){this.repo=repo;}
 @EventHandler public void on(BeneficiaryCreatedEvent e){
   if(!repo.existsById(e.getId())) repo.save(new BeneficiaryEntity(e.getId(),e.getNom(),e.getPrenom(),e.getRib(),e.getType()));
   System.out.println("Beneficiary projection saved: "+e.getId());
 }
}
