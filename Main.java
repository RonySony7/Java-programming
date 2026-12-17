import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Category food = new Category("Food", 50, 200);
        BankAccount account = new BankAccount(500, 100);

        Expense grocery = new Expense("Grocery", 60,
                food, LocalDate.now(), "Weekly shopping");

        account.withdraw(grocery.getAmount());

        System.out.println(grocery.getDetails());
        System.out.println("Remaining Balance: £" + account.getBalance());

        if (food.isLimitExceeded(grocery.getAmount())) {
            AlertNotification alert = new AlertNotification();
            alert.sendNotification("Spending limit exceeded for Food category.");
        }
    }
}
