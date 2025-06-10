import java.util.*;
public class PowerCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base and the exponent : ");
        int base = sc.nextInt();
        int exp = sc.nextInt();
        double Power = Math.pow(base , exp);
        System.out.println("The result is :" + Power);
        sc.close();
    }
}