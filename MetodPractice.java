public class MetodPractice {
    static double withdraw(double balance, double amount) {
        if (amount > 0 && amount <= balance) {
            return balance - amount;
        } else {
            return balance;
        }

    }

    static boolean hasEnoughMoney(double balance, double amount) {
        return amount > 0 && amount <= balance;
    }

    public static void main(String[] args) {
        double results = withdraw(1000, 1500);
        System.out.println(results);
        boolean result = hasEnoughMoney(1000, 200);
        System.out.println(result);

    }
}
