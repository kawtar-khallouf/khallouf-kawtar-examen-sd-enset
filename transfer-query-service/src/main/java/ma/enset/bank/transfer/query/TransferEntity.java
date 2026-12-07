package ma.enset.bank.transfer.query;
import jakarta.persistence.*;
import java.math.BigDecimal;
import ma.enset.bank.contracts.*;
@Entity
@Table(name="transfers")
public class TransferEntity {
 @Id public String id;
 public String beneficiaryId,sourceRib,description,createdAt,lastChangedAt;
 @Column(precision=16,scale=2) public BigDecimal amount;
 @Enumerated(EnumType.STRING) public TransferType type;
 @Enumerated(EnumType.STRING) public TransferStatus status;
 public TransferEntity(){}
 public TransferEntity(TransferCreatedEvent e){
  id=e.getId();beneficiaryId=e.getBeneficiaryId();sourceRib=e.getSourceRib();amount=e.getAmount();
  description=e.getDescription();createdAt=e.getCreatedAt();type=e.getType();status=e.getStatus();
 }
}
