package ma.enset.bank.transfer.command;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import ma.enset.bank.contracts.TransferStatus;
public class ChangeTransferStatusCommand {
 @TargetAggregateIdentifier private String id;
 private TransferStatus status;
 public ChangeTransferStatusCommand(){}
 public ChangeTransferStatusCommand(String id,TransferStatus status){this.id=id;this.status=status;}
 public String getId(){return id;}
 public TransferStatus getStatus(){return status;}
}
