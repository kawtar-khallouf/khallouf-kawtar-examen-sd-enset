package ma.enset.bank.contracts;
import java.math.BigDecimal;
import java.math.BigInteger;

public final class BusinessRules {
  private BusinessRules() {}
  // POC: contrôle de format RIB marocain (24 chiffres) et modulo 97.
  // Cette vérification ne confirme pas l'existence du compte.
  public static boolean validRib(String rib) {
    return rib != null && rib.matches("[0-9]{24}")
        && new BigInteger(rib).mod(BigInteger.valueOf(97)).equals(BigInteger.ZERO);
  }
  public static boolean allowedAmount(BigDecimal amount) {
    return amount != null && amount.compareTo(new BigDecimal("100.00")) > 0;
  }
  public static boolean sufficientBalance(BigDecimal amount, BigDecimal balance) {
    return amount != null && balance != null && balance.compareTo(amount) >= 0;
  }
  public static boolean allowedTransition(TransferStatus from, TransferStatus to) {
    return from == TransferStatus.PENDING && to != null && to != TransferStatus.PENDING;
  }
}
