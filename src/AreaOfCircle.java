import java.util.*;
public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the Circle : ");
        int radius = sc.nextInt();
        double Area = (3.14) * (Math.pow(radius , 2));
        System.out.println("Area of the given radius circle is " + Area + " Sqaure units");
        sc.close();
    }
}