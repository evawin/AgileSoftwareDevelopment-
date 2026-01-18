package ie.atu.dip;

import java.util.ArrayList;
import java.util.List;

public class BankingApp {
    private final List<Account> accounts;
    private double totalDeposits;

    public BankingApp() {
        this.accounts = new ArrayList<>();
        this.totalDeposits = 0;
    }

    public void addAccount(String accountHolder, double initialDeposit) {
        Account newAccount = new Account(accountHolder, initialDeposit);
        accounts.add(newAccount);
        totalDeposits += initialDeposit;
    }

    public Account findAccount(String name) {
        return accounts.stream()
                .filter(a -> a.getAccountHolder().equals(name))
                .findFirst()
                .orElse(null);
    }

    public boolean deposit(String accountHolder, double amount) {
        Account acc = findAccount(accountHolder);
        if (acc == null) return false;
        acc.deposit(amount);
        totalDeposits += amount;
        return true;
    }

    public boolean withdraw(String accountHolder, double amount) {
        Account acc = findAccount(accountHolder);
        if (acc != null && acc.withdraw(amount)) {
            totalDeposits -= amount;
            return true;
        }
        return false;
    }

    public boolean approveLoan(String accountHolder, double amount) {
        Account acc = findAccount(accountHolder);
        if (acc == null || amount > totalDeposits) return false;
        acc.approveLoan(amount);
        totalDeposits -= amount;
        return true;
    }

    public boolean repayLoan(String accountHolder, double amount) {
        Account acc = findAccount(accountHolder);
        if (acc != null && acc.repayLoan(amount)) {
            totalDeposits += amount;
            return true;
        }
        return false;
    }

    public Double getBalance(String name) {
        Account acc = findAccount(name);
        return acc != null ? acc.getBalance() : null;
    }

    public Double getLoan(String name) {
        Account acc = findAccount(name);
        return acc != null ? acc.getLoan() : null;
    }

    public double getTotalDeposits() {
        return totalDeposits;
    }
}
