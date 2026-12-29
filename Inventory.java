import java.util.ArrayList;
import java.util.Scanner;
public class Inventory {
    public static void main(String []args ){
        ArrayList<String> products = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        for(int i = 0; i < 5; i++){
            System.out.print("Enter product: ");
            String product = in.nextLine();
            products.add(product);
        }
        System.out.println("REGISTERD PRODUCTS");
        for(int j = 0; j < products.size(); j++){
            System.out.println((j+1)+"."+products.get(j));
        }
        System.out.println("Product to search:");
        String responce = in.nextLine();
        if(products.contains(responce)){
            System.out.println("Product found!");
        }
        else {
            System.out.println("Product not found!");
        }
        System.out.print("Remove a product: ");
        responce = in.nextLine();
        if(products.remove(responce)){
        products.remove(responce);
        System.out.println(responce+" removed successfully!");
        System.out.print("Enter new product:");
        String newProduct = in.nextLine();
        products.add(newProduct);
        System.out.println(" Added successfully");
        }
        else{
            System.out.println("No such product found!");
        }
        in.close();
    }
}
