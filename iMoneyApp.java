import java.util.ArrayList;

public class iMoneyApp {

    private ArrayList<Transaction> transactions;
    private ArrayList<Category> categories;
    private ArrayList<SavingGoal> savingGoals;
    private BankAccount bankAccount;
    private NotificationService notificationService;

    public iMoneyApp(BankAccount bankAccount) {
        this.transactions = new ArrayList<>();
        this.categories = new ArrayList<>();
        this.savingGoals = new ArrayList<>();
        this.bankAccount = bankAccount;
        this.notificationService = new AlertNotification();
    }

    public void addCategory(Category category) {
        categories.add(category);
    }

    public Category getCategory(String categoryName) {
        for (Category category : categories) {
            if (category.getCategoryName().equalsIgnoreCase(categoryName)) {
                return category;
            }
        }
        return null;
    }

    public void addSavingGoal(SavingGoal goal) {
        savingGoals.add(goal);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        double impact = transaction.calculateImpact();
        if (impact > 0) {
            bankAccount.deposit(impact);
        } else {
            bankAccount.withdraw(-impact);
        }
        notificationService.sendNotification("Transaction added: " + transaction.getDetails());
    }

    public void displayTransactions() {
        for (Transaction t : transactions) {
            System.out.println(t.getDetails());
        }
    }

    public void displaySavingGoals() {
        for (SavingGoal goal : savingGoals) {
            System.out.println(goal.getDetails());
        }
    }

    public void checkOverdraft() {
        double charge = bankAccount.calculateOverdraftCharge();
        if (charge > 0) {
            notificationService.sendNotification("Overdraft charge applied: " + charge);
        }
    }
}
