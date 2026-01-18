package ie.atu.dip;

public class Account {
    private final String accountHolder;
    private double balance;
    private double loan;

    public Account(String accountHolder, double initialDeposit) {
        if (initialDeposit < 0) throw new IllegalArgumentException("Initial deposit cannot be negative");
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
        this.loan = 0;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public double getLoan() {
        return loan;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }

    public void approveLoan(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Loan must be positive");
        loan += amount;
    }

    public boolean repayLoan(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Repayment must be positive");
        if (amount > loan) return false;
        loan -= amount;
        return true;
    }
}
