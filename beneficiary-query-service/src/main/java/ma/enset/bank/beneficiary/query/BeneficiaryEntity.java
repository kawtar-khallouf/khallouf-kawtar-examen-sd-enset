package ma.enset.bank.beneficiary.query;
import jakarta.persistence.*;
import ma.enset.bank.contracts.PersonType;
@Entity
@Table(name="beneficiaries")
public class BeneficiaryEntity {
 @Id public String id;
 public String nom,prenom,rib;
 @Enumerated(EnumType.STRING) public PersonType type;
 public BeneficiaryEntity(){}
 public BeneficiaryEntity(String id,String nom,String prenom,String rib,PersonType type){this.id=id;this.nom=nom;this.prenom=prenom;this.rib=rib;this.type=type;}
}
