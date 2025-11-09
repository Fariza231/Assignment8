package bankingsystem.model;

import java.math.BigDecimal;
import bankingsystem.interfaces.Account;
import bankingsystem.interfaces.AccountVisitor;

public class SavingsAccount implements Account {
    private final String id;
    private BigDecimal balance;
    private final BigDecimal annualInterestRate;

    public SavingsAccount(String id, BigDecimal balance, BigDecimal annualInterestRate) {
        this.id = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    public BigDecimal getAnnualInterestRate() {
        return annualInterestRate;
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
