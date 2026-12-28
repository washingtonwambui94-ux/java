import java.util.Scanner;
public class Switch{
    public static void main(String []args){
        //int day;
        Scanner in = new Scanner(System.in);
        System.out.print("Enter day number: ");
        int day = in.nextInt();
        switch(day){
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
                default:
                    System.out.println("invalid input");
                    break;
        }
        in.close();
    }
}