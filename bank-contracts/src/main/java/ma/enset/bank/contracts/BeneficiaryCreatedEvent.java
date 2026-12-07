package ma.enset.bank.contracts;
public class BeneficiaryCreatedEvent {
  private String id, nom, prenom, rib;
  private PersonType type;
  public BeneficiaryCreatedEvent() {}
  public BeneficiaryCreatedEvent(String id,String nom,String prenom,String rib,PersonType type) {
    this.id=id;this.nom=nom;this.prenom=prenom;this.rib=rib;this.type=type;
  }
  public String getId(){return id;}
  public String getNom(){return nom;}
  public String getPrenom(){return prenom;}
  public String getRib(){return rib;}
  public PersonType getType(){return type;}
}
