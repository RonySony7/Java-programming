import java.time.LocalDate;

public class Expense extends Transaction {

    public Expense(String itemName, double amount, Category category,
            LocalDate date, String comments) {
        super(itemName, amount, category, date, comments);
    }

    @Override
    public double calculateImpact() {
        return -getAmount();
    }
}
