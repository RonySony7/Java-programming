public class Category {

    private String categoryName;
    private double weeklyLimit;
    private double monthlyLimit;

    public Category(String categoryName, double weeklyLimit, double monthlyLimit) {
        this.categoryName = categoryName;
        this.weeklyLimit = weeklyLimit;
        this.monthlyLimit = monthlyLimit;
    }

    // Getters
    public String getCategoryName() {
        return categoryName;
    }

    public double getWeeklyLimit() {
        return weeklyLimit;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    // Setters
    public void setWeeklyLimit(double weeklyLimit) {
        this.weeklyLimit = weeklyLimit;
    }

    public void setMonthlyLimit(double monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }

    public boolean isLimitExceeded(double totalAmount) {
        return totalAmount > weeklyLimit || totalAmount > monthlyLimit;
    }
}