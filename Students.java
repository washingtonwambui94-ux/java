import java.util.ArrayList;
import java.util.Scanner;

public class Students {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter student name: ");
            String name = in.nextLine();
            students.add(name);
        }
        System.out.println("Registered students are: ");
        for (int j = 0; j < students.size(); j++) {
            System.out.println(students.get(j));
        }
        System.out.println("Searching for any students? 'yes' / 'no'");
        String response = in.nextLine();
        if (response.equalsIgnoreCase("yes")) {
            System.out.print("Enter the student name:");
            String name = in.nextLine();
            System.out.println(students.contains(name) + ", " + name + " is in our list");
        } else if (response.equalsIgnoreCase("no")) {
            System.out.println("No students to be searched");
        } else {
            System.out.println("Invalid input");
        }
        System.out.println("Remove any student in particular? 'yes' / 'no' ");
        response = in.nextLine();
        if (response.equalsIgnoreCase("Yes")) {
            System.out.println("Which student do you want to remove?");
            String name = in.nextLine();
            students.remove(name);
            System.out.println(name + " removed successfully");
            System.out.println("New student list is: " + students);
        } else if (response.equalsIgnoreCase("no")) {
            System.out.println("No removal done");
        } else {
            System.out.println("Invalid input");
        }
        in.close();
    }
}
