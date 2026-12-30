import java.util.Scanner;
public class ATMPractice {
    static boolean hasEnoughMoney(double balance, double amount) {
        return amount > 0 && amount <= balance;
    }

    static double withdraw(double balance, double amount) {
        if (hasEnoughMoney(amount, amount)) {
            return balance - amount;
        }

        else {
            return balance;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter balance for testing: ");
        double balance = in.nextDouble();
        System.out.print("Enter amount: ");
        double amount = in.nextDouble();
        System.out.println("New balance "+withdraw(balance, amount));
        in.close();
    }
}