package ma.enset.bank.contracts;
import java.math.BigDecimal;
public class TransferCreatedEvent {
  private String id, beneficiaryId, sourceRib, description, createdAt;
  private BigDecimal amount;
  private TransferType type;
  private TransferStatus status;
  public TransferCreatedEvent() {}
  public TransferCreatedEvent(String id,String beneficiaryId,String sourceRib,BigDecimal amount,
          String description,String createdAt,TransferType type,TransferStatus status) {
    this.id=id;this.beneficiaryId=beneficiaryId;this.sourceRib=sourceRib;this.amount=amount;
    this.description=description;this.createdAt=createdAt;this.type=type;this.status=status;
  }
  public String getId(){return id;}
  public String getBeneficiaryId(){return beneficiaryId;}
  public String getSourceRib(){return sourceRib;}
  public BigDecimal getAmount(){return amount;}
  public String getDescription(){return description;}
  public String getCreatedAt(){return createdAt;}
  public TransferType getType(){return type;}
  public TransferStatus getStatus(){return status;}
}
