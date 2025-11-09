package bankingsystem.model;

import java.math.BigDecimal;
import bankingsystem.interfaces.Account;
import bankingsystem.interfaces.AccountVisitor;

public class CheckingAccount implements Account {
    private final String id;
    private BigDecimal balance;
    private final BigDecimal overdraftLimit;

    public CheckingAccount(String id, BigDecimal balance, BigDecimal overdraftLimit) {
        this.id = id;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public void setBalance(BigDecimal newBalance) {
        this.balance = newBalance;
    }

    @Override
    public void accept(AccountVisitor visitor) {
        visitor.visit(this);
    }
}
