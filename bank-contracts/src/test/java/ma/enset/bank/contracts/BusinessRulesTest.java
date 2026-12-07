package ma.enset.bank.contracts;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class BusinessRulesTest {
  @Test void ribValidation(){
    assertTrue(BusinessRules.validRib("007810000000000000000109"));
    assertFalse(BusinessRules.validRib("007810000000000000000110"));
    assertFalse(BusinessRules.validRib("abc"));
  }
  @Test void transferBusinessRules(){
    assertFalse(BusinessRules.allowedAmount(new BigDecimal("100")));
    assertTrue(BusinessRules.allowedAmount(new BigDecimal("101")));
    assertFalse(BusinessRules.sufficientBalance(new BigDecimal("30000"),new BigDecimal("25000")));
    assertTrue(BusinessRules.allowedTransition(TransferStatus.PENDING,TransferStatus.EXECUTED));
    assertFalse(BusinessRules.allowedTransition(TransferStatus.EXECUTED,TransferStatus.CANCELED));
  }
}
