import java.util.Scanner;
public class ProfitCalculator {
    static double calculateProfit(double sellingPrice, double buyingPrice){
        return sellingPrice - buyingPrice;
    }
    static boolean isProfitable(double sellingPrice, double buyingPrice){
        return sellingPrice > buyingPrice;
    }
    public static void main(String []args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter buying price: ");
        double buyingPrice = in.nextDouble();
        System.out.print("Enter selling price: ");
        double sellingPrice = in.nextDouble();
        System.out.println(isProfitable(sellingPrice, buyingPrice));
        System.out.println(calculateProfit(sellingPrice, buyingPrice));
        if(isProfitable(sellingPrice, buyingPrice)){
            System.out.println("The product is profitable.");
        } else{
            System.out.println("The product is not profitable.");
        }
        in.close();
    }
}
