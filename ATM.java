import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

public class ATM {

    private HashMap<Integer, Account> accounts;
    private Stack<Transaction> history;

    public ATM() {
        accounts = new HashMap<>();
        history = new Stack<>();

        accounts.put(1234, new Account(1234, 10000.0));
    }

    public void login(Scanner sc) {

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!accounts.containsKey(pin)) {
            System.out.println("Invalid PIN!");
            return;
        }

        Account account = accounts.get(pin);

        while (true) {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Undo Last Transaction");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Balance: Rs" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    history.push(new Transaction("Deposit", deposit));
                    System.out.println("Deposit Successful!");
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double withdraw = sc.nextDouble();

                    if (account.withdraw(withdraw)) {
                        history.push(new Transaction("Withdraw", withdraw));
                        System.out.println("Withdrawal Successful!");
                    } else {
                        System.out.println("Insufficient Balance!");
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("No Transactions.");
                    } else {
                        for (Transaction t : history) {
                            System.out.println(t.getType() + " : ₹" + t.getAmount());
                        }
                    }
                    break;

                case 5:
                    if (history.isEmpty()) {
    System.out.println("No transaction to undo.");
} else {

    Transaction last = history.pop();

    if (last.getType().equals("Deposit")) {
        account.withdraw(last.getAmount());
    } else if (last.getType().equals("Withdraw")) {
        account.deposit(last.getAmount());
    }

    System.out.println("Last transaction undone successfully.");
}
                    break;

                case 6:
                    System.out.println("Logged Out Successfully.");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}