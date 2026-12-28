import java.util.Scanner;

public class IfCalculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter num1 ");
        int num1 = in.nextInt();
        System.out.println("Choose an operator: + , - , * , / ");
        char operator = in.next().charAt(0);
        System.out.println("Enter num2");
        int num2 = in.nextInt();

        if (operator == '+') {
            System.out.println(num1 + num2);
        } else if (operator == '-') {
            System.out.println(num1 - num2);
        } else if (operator == '*') {
            System.out.println(num1 * num2);
        } else if (operator == '/') {
            System.out.println(num1 / num2);
        } else {
            System.out.println("error!");
        }

        in.close();
    }
}