import java.util.*;
public class PerimeterOfRec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length and the breadth of the Rectangle in meters: ");
        int len = sc.nextInt();
        int bre = sc.nextInt();
        double Per = 2 * (len + bre);
        System.out.println("Perimeter of the Rectangle is " + Per + " meters");
        sc.close();
    }
}