package bankingsystem;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import bankingsystem.interfaces.Account;
import bankingsystem.model.SavingsAccount;
import bankingsystem.model.CheckingAccount;
import bankingsystem.visitor.InterestVisitor;
import bankingsystem.visitor.ReportVisitor;

public class Main {
    public static void main(String[] args) {
        List<Account> accounts = Arrays.asList(
                new SavingsAccount("S001", new BigDecimal("1500.00"), new BigDecimal("0.03")),
                new CheckingAccount("C001", new BigDecimal("300.00"), new BigDecimal("500.00"))
        );

        System.out.println("=== Before Interest ===");
        ReportVisitor report = new ReportVisitor();
        accounts.forEach(a -> a.accept(report));

        InterestVisitor interest = new InterestVisitor(BigDecimal.valueOf(1.0 / 12.0));
        accounts.forEach(a -> a.accept(interest));

        System.out.println("\n=== After Interest ===");
        accounts.forEach(a -> a.accept(report));
    }
}
