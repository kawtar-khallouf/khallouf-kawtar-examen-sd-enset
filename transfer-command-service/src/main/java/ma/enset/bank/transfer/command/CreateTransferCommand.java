package ma.enset.bank.transfer.command;
import java.math.BigDecimal;
import ma.enset.bank.contracts.TransferType;
public class CreateTransferCommand {
 private String id,beneficiaryId,sourceRib,description;
 private BigDecimal amount;
 private TransferType type;
 public CreateTransferCommand(){}
 public CreateTransferCommand(String id,String beneficiaryId,String sourceRib,BigDecimal amount,String description,TransferType type){
  this.id=id;this.beneficiaryId=beneficiaryId;this.sourceRib=sourceRib;this.amount=amount;this.description=description;this.type=type;
 }
 public String getId(){return id;}
 public String getBeneficiaryId(){return beneficiaryId;}
 public String getSourceRib(){return sourceRib;}
 public BigDecimal getAmount(){return amount;}
 public String getDescription(){return description;}
 public TransferType getType(){return type;}
}
