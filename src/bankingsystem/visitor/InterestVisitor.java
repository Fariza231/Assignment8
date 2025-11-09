package bankingsystem.visitor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import bankingsystem.interfaces.AccountVisitor;
import bankingsystem.model.SavingsAccount;
import bankingsystem.model.CheckingAccount;

public class InterestVisitor implements AccountVisitor {
    private final BigDecimal monthlyRate;

    public InterestVisitor(BigDecimal monthlyRate) {
        this.monthlyRate = monthlyRate;
    }

    @Override
    public void visit(SavingsAccount account) {
        BigDecimal interest = account.getBalance()
                .multiply(account.getAnnualInterestRate())
                .multiply(monthlyRate)
                .setScale(2, RoundingMode.HALF_UP);
        account.setBalance(account.getBalance().add(interest));
    }

    @Override
    public void visit(CheckingAccount account) {
        // Checking accounts usually have no interest
    }
}
