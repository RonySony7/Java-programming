import java.time.LocalDate;

public abstract class Transaction {

    private String itemName;
    private double amount;
    private Category category;
    private LocalDate date;
    private String comments;

    public Transaction(String itemName, double amount, Category category,
            LocalDate date, String comments) {
        this.itemName = itemName;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.comments = comments;
    }

    // Getters
    public String getItemName() {
        return itemName;
    }

    public double getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getComments() {
        return comments;
    }

    // Abstract Method
    public abstract double calculateImpact();

    public String getDetails() {
        return itemName + " | £" + amount + " | " +
                category.getCategoryName() + " | " +
                date + " | " + comments;
    }
}