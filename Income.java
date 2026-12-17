import java.time.LocalDate;

public class Income extends Transaction {

    public Income(String itemName, double amount, Category category,
            LocalDate date, String comments) {
        super(itemName, amount, category, date, comments);
    }

    @Override
    public double calculateImpact() {
        return getAmount();
    }
}
