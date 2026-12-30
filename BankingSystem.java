import java.util.ArrayList;
import java.util.Scanner;

public class BankingSystem {
    public static void main(String[] args) {
        double balance = 1000;
        ArrayList<String> transactions = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        System.out.println("===== MY BANK =====");

        while (true) {
            System.out.println("1. Check balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View transactions");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = in.nextInt();
            if (choice == 1) {
                System.out.println("Your balance is Ksh" + balance);
            } else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                double amount = in.nextDouble();
                if(amount > 0){
                balance = balance + amount;
                System.out.println("Deposit successfull");
                System.out.println("New balance: Ksh" + balance);
                transactions.add("Deposited: Ksh" + amount);
                }
                else{
                    System.out.println("Invalid input or insuficient funds");
                }
            } else if (choice == 3) {
                System.out.print("Enter amount to withdraw ");
                double amount = in.nextDouble();
                if (amount > 0 && amount <= balance) {
                    balance = balance - amount;
                    System.out.println("Withdraw successful1");
                    System.out.println("New balance is: Ksh " + balance);
                    transactions.add("Withdrew: Ksh" + amount);
                } else {
                    System.out.println("Insuficient funds");
                }

            } else if (choice == 4) {
                System.out.println("===== TRANSACTION HISTORY =====");
                if (transactions.isEmpty()) {
                    System.out.println("No transaction history");
                } else {
                    for (int i = 0; i < transactions.size(); i++) {
                        System.out.println((i+1)+". "+transactions.get(i));
                    }
                    System.out.println("Balance is: Ksh" + balance);
                }
            } else if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }

        }
        in.close();
    }
}
