package ma.enset.bank.transfer.query;
import ma.enset.bank.contracts.*;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.config.ProcessingGroup;
import org.springframework.stereotype.Component;
@Component
@ProcessingGroup("transfer-projection")
public class TransferProjection {
 private final TransferRepository repository;
 public TransferProjection(TransferRepository repository){this.repository=repository;}
 @EventHandler public void on(TransferCreatedEvent e){
  if(!repository.existsById(e.getId()))repository.save(new TransferEntity(e));
  System.out.println("Transfer projected: "+e.getId());
 }
 @EventHandler public void on(TransferStatusChangedEvent e){
  repository.findById(e.getId()).ifPresent(t->{t.status=e.getStatus();t.lastChangedAt=e.getChangedAt();repository.save(t);});
  System.out.println("Transfer status projected: "+e.getId()+" -> "+e.getStatus());
 }
}
