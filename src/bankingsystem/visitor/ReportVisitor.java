package bankingsystem.visitor;

import bankingsystem.interfaces.AccountVisitor;
import bankingsystem.model.SavingsAccount;
import bankingsystem.model.CheckingAccount;

public class ReportVisitor implements AccountVisitor {
    @Override
    public void visit(SavingsAccount account) {
        System.out.println("SavingsAccount ID: " + account.getId() +
                ", Balance: " + account.getBalance() +
                ", Rate: " + account.getAnnualInterestRate());
    }

    @Override
    public void visit(CheckingAccount account) {
        System.out.println("CheckingAccount ID: " + account.getId() +
                ", Balance: " + account.getBalance() +
                ", Overdraft: " + account.getOverdraftLimit());
    }
}
