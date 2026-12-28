import java.util.Scanner;
import java.util.ArrayList;

public class GradeCalculator {
    public static void main(String[] args) {
        ArrayList<Integer> score = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        for (int i = 0; i < 7; i++) {
            System.out.print("Enter subject marks: ");
            int marks = in.nextInt();
            score.add(marks);
        }
        System.out.println("Your scores are:");
        for(int j = 0; j < score.size(); j++){
            System.out.println(score.get(j));
        }
        in.close();
    }
}
