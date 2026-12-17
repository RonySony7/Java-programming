public class BankAccount {

    private String accountNumber;
    private double balance;
    private double overdraftLimit;

    public BankAccount(double balance, double overdraftLimit) {
        this.accountNumber = "12345";
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Setters
    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    // Business Methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= -overdraftLimit) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal denied: Overdraft limit exceeded.");
        }
    }

    public double calculateOverdraftCharge() {
        if (balance < 0) {
            return Math.abs(balance) * 0.0009; // 9p per £100 daily
        }
        return 0;
    }
}