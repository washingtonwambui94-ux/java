import java.util.Scanner;

public class GradeCalculatorr {

    // Returns the letter grade for a score
    static String getGrade(int score) {
        if (score < 0 || score > 100) return "Invalid";
        if (score >= 70) return "A";
        if (score >= 60) return "B";
        if (score >= 50) return "C";
        if (score >= 40) return "D";
        return "F";
    }

    // Returns a descriptive remark
    static String getRemark(String grade) {
        switch (grade) {
            case "A": return "Excellent!";
            case "B": return "Great!";
            case "C": return "Good!";
            case "D": return "Pass";
            case "F": return "Fail!";
            default:  return "Invalid score";
        }
    }

    // Computes the average of an array of scores
    static double average(int[] scores) {
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.length;
    }

    // Finds the highest score
    static int max(int[] scores) {
        int m = scores[0];
        for (int s : scores) if (s > m) m = s;
        return m;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("How many students? ");
        int n = in.nextInt();

        int[] scores = new int[n];
        String[] grades = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter score for student " + (i + 1) + ": ");
            scores[i] = in.nextInt();
            grades[i] = getGrade(scores[i]);
        }

        System.out.println("\n--- Results ---");
        System.out.printf("%-10s %-8s %-12s%n", "Student", "Score", "Grade");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-10d %-8d %-6s %s%n",
                    i + 1, scores[i], grades[i], getRemark(grades[i]));
        }

        System.out.printf("%nAverage: %.2f%n", average(scores));
        System.out.println("Highest: " + max(scores));

        in.close();
    }
}