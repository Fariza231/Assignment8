package bankingsystem.interfaces;

import bankingsystem.model.SavingsAccount;
import bankingsystem.model.CheckingAccount;

public interface AccountVisitor {
    void visit(SavingsAccount account);
    void visit(CheckingAccount account);
}
