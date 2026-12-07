package ma.enset.bank.transfer.command;
import ma.enset.bank.contracts.*;
import java.math.BigDecimal;
import java.time.Instant;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class TransferAggregate {
 @AggregateIdentifier private String id;
 private TransferStatus status;
 protected TransferAggregate(){}
 @CommandHandler public TransferAggregate(CreateTransferCommand cmd){
   if(cmd.getBeneficiaryId()==null||cmd.getBeneficiaryId().isBlank())throw new IllegalArgumentException("Bénéficiaire obligatoire");
   if(cmd.getType()==null) throw new IllegalArgumentException("Type virement obligatoire");
   if(!BusinessRules.validRib(cmd.getSourceRib()))throw new IllegalArgumentException("RIB compte débité invalide");
   if(!BusinessRules.allowedAmount(cmd.getAmount()))throw new IllegalArgumentException("Montant strictement supérieur à 100 DH requis");
   if(!simulerVerificationSolde(cmd.getSourceRib(),cmd.getAmount())) throw new IllegalArgumentException("Solde simulé insuffisant");
   AggregateLifecycle.apply(new TransferCreatedEvent(cmd.getId(),cmd.getBeneficiaryId(),cmd.getSourceRib(),
      cmd.getAmount(),cmd.getDescription(),Instant.now().toString(),cmd.getType(),TransferStatus.PENDING));
 }
 // Simulation pédagogique: 25000 DH sur chaque RIB valide; aucun véritable débit bancaire.
 private boolean simulerVerificationSolde(String sourceRib,BigDecimal amount){
  return BusinessRules.sufficientBalance(amount,new BigDecimal("25000.00"));
 }
 @CommandHandler public void change(ChangeTransferStatusCommand cmd){
  if(!BusinessRules.allowedTransition(status,cmd.getStatus()))
    throw new IllegalArgumentException("Transition interdite de "+status+" vers "+cmd.getStatus());
  AggregateLifecycle.apply(new TransferStatusChangedEvent(id,cmd.getStatus(),Instant.now().toString()));
 }
 @EventSourcingHandler public void on(TransferCreatedEvent e){id=e.getId();status=e.getStatus();}
 @EventSourcingHandler public void on(TransferStatusChangedEvent e){status=e.getStatus();}
}
