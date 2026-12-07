package ma.enset.bank.contracts;
public class TransferStatusChangedEvent {
  private String id, changedAt;
  private TransferStatus status;
  public TransferStatusChangedEvent() {}
  public TransferStatusChangedEvent(String id,TransferStatus status,String changedAt){
    this.id=id;this.status=status;this.changedAt=changedAt;
  }
  public String getId(){return id;}
  public TransferStatus getStatus(){return status;}
  public String getChangedAt(){return changedAt;}
}
