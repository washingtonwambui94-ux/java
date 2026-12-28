import java.util.Arrays;
public class Array {
    public static void main(String []args){
        String[] students = {"John", "Washington", "Jane", "Mitchell", "Esther"};
        System.out.println(Arrays.toString(students));
        System.out.println("All the students are: "+students.length);
        students [2]= "Mary";
        System.out.println("Updated students are: "+Arrays.toString(students));
        for(int i = 0; i<students.length; i++){
            System.out.println(students[i]);
        }
    }
}
