import java.util.Arrays;
public class CharArray {
    
    public static void main(String []args ){

        char [] alphabet = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };
        for (int i = 0; i < alphabet.length; i++){
            System.out.println(alphabet[i]+ " ");
        }

        int[] numbers = {4, 6, 7, 2, 7};
        System.out.println(Arrays.toString(numbers));

    }

}
