import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("enter num1");
        int num1 = in.nextInt();
        System.out.println("choose operator from these: +  ,  -  ,   /  ,   *  ");
        char operator = in.next().charAt(0);
        System.out.println("Enter num2");
        int num2 = in.nextInt();

        switch (operator) {
            case '+':
                System.out.println(num1 + num2);
                break;
            case '-':
                System.out.println(num1 - num2);
                break;
            case '*':
                System.out.println(num1 * num2);
                break;
            case '/':
                System.out.println(num1 / num2);
                break;
            default:
                System.out.println("error");
                break;
        }
        

        in.close();
    }

}
