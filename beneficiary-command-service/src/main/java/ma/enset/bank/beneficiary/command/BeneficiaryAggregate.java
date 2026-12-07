package ma.enset.bank.beneficiary.command;
import ma.enset.bank.contracts.*;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;

@Aggregate
public class BeneficiaryAggregate {
  @AggregateIdentifier private String id;
  private String nom,prenom,rib;
  private PersonType type;
  protected BeneficiaryAggregate(){}
  @CommandHandler
  public BeneficiaryAggregate(CreateBeneficiaryCommand cmd){
    if(cmd.getNom()==null||cmd.getNom().isBlank()||cmd.getPrenom()==null||cmd.getPrenom().isBlank())
      throw new IllegalArgumentException("Nom et prénom obligatoires");
    if(cmd.getType()==null) throw new IllegalArgumentException("Type personne obligatoire");
    if(!simulerValidationRibREST(cmd.getRib())) throw new IllegalArgumentException("RIB marocain invalide (24 chiffres et clé modulo 97)");
    AggregateLifecycle.apply(new BeneficiaryCreatedEvent(cmd.getId(),cmd.getNom(),cmd.getPrenom(),cmd.getRib(),cmd.getType()));
  }
  private boolean simulerValidationRibREST(String rib){return BusinessRules.validRib(rib);}
  @EventSourcingHandler public void on(BeneficiaryCreatedEvent event){
    id=event.getId();nom=event.getNom();prenom=event.getPrenom();rib=event.getRib();type=event.getType();
  }
}
