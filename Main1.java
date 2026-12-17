import java.time.LocalDate;

public class Main1 {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(500, 100);
        iMoneyApp app = new iMoneyApp(account);

        // Categories
        app.addCategory(new Category("Food", 100, 400));
        app.addCategory(new Category("Transport", 80, 300));
        app.addCategory(new Category("Entertainment", 70, 250));

        // Saving Goals
        app.addSavingGoal(new SavingGoal("Car Fund", 50, 0, 2000, LocalDate.of(2026, 12, 31)));
        app.addSavingGoal(new SavingGoal("Vacation", 0, 30, 1500, LocalDate.of(2026, 8, 1)));
        app.addSavingGoal(new SavingGoal("Laptop", 0, 40, 1200, LocalDate.of(2026, 6, 15)));

        // Transactions
        app.addTransaction(new Expense("Groceries", 150, app.getCategory("Food"), LocalDate.now(), "Weekly shopping"));
        app.addTransaction(
                new Expense("Bus Ticket", 60, app.getCategory("Transport"), LocalDate.now(), "Monthly pass"));
        app.addTransaction(new Expense("Cinema", 90, app.getCategory("Entertainment"), LocalDate.now(), "Movie night"));

        System.out.println("\n--- All Transactions ---");
        app.displayTransactions();

        System.out.println("\n--- Saving Goals ---");
        app.displaySavingGoals();

        app.checkOverdraft();

        System.out.println("\nFinal Balance: " + account.getBalance());
    }
}
