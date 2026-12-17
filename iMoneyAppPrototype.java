import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class iMoneyAppPrototype {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Transaction> transactions = new ArrayList<>();
        ArrayList<Category> categories = new ArrayList<>();
        ArrayList<SavingGoal> savingGoals = new ArrayList<>();

        NotificationService notifier = new AlertNotification();

        // Create Bank Account

        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();

        System.out.print("Enter overdraft limit: ");
        double overdraftLimit = scanner.nextDouble();

        BankAccount account = new BankAccount(balance, overdraftLimit);

        // Create Categories

        categories.add(new Category("Food", 50, 200));
        categories.add(new Category("Bills", 53, 212));
        categories.add(new Category("Transport", 40, 150));
        categories.add(new Category("Shopping", 60, 250));

        // Enter Transactions

        System.out.print("\nHow many transactions would you like to enter? ");
        int transactionCount = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < transactionCount; i++) {

            System.out.println("\nEnter details for transaction " + (i + 1));

            System.out.print("Item name: ");
            String itemName = scanner.nextLine();

            System.out.print("Amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Category (Food/Bills/Transport/Shopping): ");
            String categoryName = scanner.nextLine();

            System.out.print("Comments: ");
            String comments = scanner.nextLine();

            Category selectedCategory = null;

            for (Category c : categories) {
                if (c.getCategoryName().equalsIgnoreCase(categoryName)) {
                    selectedCategory = c;
                    break;
                }
            }

            if (selectedCategory != null) {

                Transaction transaction = new Expense(itemName, amount, selectedCategory, LocalDate.now(), comments);

                transactions.add(transaction);

                account.withdraw(amount);

            } else {
                System.out.println("Invalid category. Transaction skipped.");
            }
        }

        // Display Overview

        System.out.println("\n========== COMPLETE EXPENSE OVERVIEW ==========\n");

        for (Transaction t : transactions) {
            System.out.println(
                    "Item: " + t.getItemName()
                            + " | Amount: £" + t.getAmount()
                            + " | Category: "
                            + t.getCategory().getCategoryName()
                            + " | Date: " + t.getDate()
                            + " | Comments: "
                            + t.getComments());
        }

        // Category Analysis

        System.out.println("\n========== CATEGORY TOTALS ==========\n");

        double highest = 0;
        String highestCategory = "";

        for (Category c : categories) {

            double total = 0;

            for (Transaction t : transactions) {
                if (t.getCategory().getCategoryName()
                        .equals(c.getCategoryName())) {
                    total += t.getAmount();
                }
            }

            System.out.println(c.getCategoryName()
                    + " Total: £" + total);

            if (total > c.getWeeklyLimit()
                    || total > c.getMonthlyLimit()) {

                notifier.sendNotification(
                        "Spending limit exceeded for "
                                + c.getCategoryName());
            }

            if (total > highest) {
                highest = total;
                highestCategory = c.getCategoryName();
            }
        }

        System.out.println("\nHighest Spending Category: "
                + highestCategory + " (£" + highest + ")");

        // Savings Goals

        System.out.print("\nHow many savings goals would you like to enter? ");
        int goalCount = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < goalCount; i++) {

            System.out.println("\nEnter details for savings goal " + (i + 1));

            System.out.print("Goal name: ");
            String goalName = scanner.nextLine();

            System.out.print("Weekly saving (0 if none): ");
            double weeklySaving = scanner.nextDouble();

            System.out.print("Monthly saving (0 if none): ");
            double monthlySaving = scanner.nextDouble();

            System.out.print("Target amount: ");
            double targetAmount = scanner.nextDouble();

            System.out.print("Target year: ");
            int year = scanner.nextInt();

            System.out.print("Target month: ");
            int month = scanner.nextInt();

            System.out.print("Target day: ");
            int day = scanner.nextInt();
            scanner.nextLine();

            SavingGoal goal = new SavingGoal(
                    goalName,
                    weeklySaving,
                    monthlySaving,
                    targetAmount,
                    LocalDate.of(year, month, day));

            savingGoals.add(goal);
        }

        System.out.println("\n========== SAVINGS GOALS ==========\n");

        for (SavingGoal goal : savingGoals) {

            System.out.println("Goal: " + goal.getGoalName());

            if (goal.getWeeklySaving() > 0) {
                System.out.println("Saving per week: £"
                        + goal.getWeeklySaving());
            }

            if (goal.getMonthlySaving() > 0) {
                System.out.println("Saving per month: £"
                        + goal.getMonthlySaving());
            }

            System.out.println("Target Amount: £"
                    + goal.getTargetAmount());

            System.out.println("Target Date: "
                    + goal.getTargetDate());

            System.out.println("-----------------------------------");
        }

        // Overdraft Check

        double charge = account.calculateOverdraftCharge();

        if (charge > 0) {
            notifier.sendNotification(
                    "Overdraft charge applied: £" + charge);
        }

        System.out.println("\nFinal Balance: £"
                + account.getBalance());

        scanner.close();
    }
}