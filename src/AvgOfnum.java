import java.util.*;
public class AvgOfnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers : ");
        int first = sc.nextInt();
        int sec = sc.nextInt();
        int third = sc.nextInt();
        double avg = (first + sec + third)/3.0;
        System.out.println("Average of the three numbers is :" + avg );
        sc.close();
    }
}