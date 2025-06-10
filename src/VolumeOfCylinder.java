import java.util.*;
public class VolumeOfCylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius and the height of the cylinder respectively:" );
        int radius = sc.nextInt();
        int h = sc.nextInt();
        double Volume = (3.14) * (Math.pow(radius , 2)) * h;
        System.out.println("Volume of the cylinder is : " + Volume + " Sqaure units");
    }
}