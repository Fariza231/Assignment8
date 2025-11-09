package bankingsystem.interfaces;

import java.math.BigDecimal;

public interface Account {
    String getId();
    BigDecimal getBalance();
    void setBalance(BigDecimal newBalance);
    void accept(AccountVisitor visitor);
}
