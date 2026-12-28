import java.util.ArrayList;
public class ArrayTwo {
    public static void main(String[]args){
        ArrayList<String> students = new ArrayList<>();
        students.add ("Mary");
        students.add ("Washington");
        students.add ("Esther");
        students.add ("Joy");
        System.out.println(students);
        System.out.println(students.get(1));
        System.out.println(students.contains("Washington"));
        System.out.println(students.size());
        students.set(3, "Gina");
        System.out.println(students);
        System.out.println(students.contains("Michael"));
        students.add("Shekinah");
        System.out.println(students);
        System.out.println(students.size());
        System.out.println(students.contains("Joy"));
    }
}
