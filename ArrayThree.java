import java.util.Scanner;
import java.util.ArrayList;
public class ArrayThree{
    public static void main(String [] args){
        ArrayList<String> students = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        for( int i = 0; i < 3; i++){
            System.out.println("Enter student name: ");
            String name = in.nextLine();
            students.add(name);
        }
        for(int j = 0; j < students.size(); j++){
            System.out.println(students.get(j));
        }
        System.out.println("Search for student");
        String name = in.nextLine();
        System.out.println(name.contains(name));
        System.out.println("Want to remove any student? Yes/No" );
        String responce = in.nextLine();
        if(responce.equalsIgnoreCase("yes")){
            System.out.println("Enter name to be removed:");
            name = in.nextLine();
            System.out.println(students.remove(name));
            //students.remove(name);
        }
        else{
            System.out.println("No changes");
        }
        System.out.println(students);
        in.close();
        }
}