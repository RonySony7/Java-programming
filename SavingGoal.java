import java.time.LocalDate;

public class SavingGoal {

    private String goalName;
    private double weeklySaving;
    private double monthlySaving;
    private double targetAmount;
    private LocalDate targetDate;
    private double currentSavedAmount;

    public SavingGoal(String goalName, double weeklySaving,
            double monthlySaving, double targetAmount,
            LocalDate targetDate) {
        this.goalName = goalName;
        this.weeklySaving = weeklySaving;
        this.monthlySaving = monthlySaving;
        this.targetAmount = targetAmount;
        this.targetDate = targetDate;
        this.currentSavedAmount = 0;
    }

    public void updateSavings(double amount) {
        if (amount > 0) {
            currentSavedAmount += amount;
        }
    }

    public boolean isGoalAchieved() {
        return currentSavedAmount >= targetAmount;
    }

    public String getGoalName() {
        return goalName;
    }

    public double getWeeklySaving() {
        return weeklySaving;
    }

    public double getMonthlySaving() {
        return monthlySaving;
    }

    public double getTargetAmount() {
        return targetAmount;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public double getCurrentSavedAmount() {
        return currentSavedAmount;
    }

    public String getDetails() {
        return String.format("%s: %.2f / %.2f", goalName, currentSavedAmount, targetAmount);
    }

}
