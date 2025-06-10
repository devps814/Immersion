import java.util.*;
public class SI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Principal , Rate and the Time :" );
        int Principal  = sc.nextInt();
        int rate = sc.nextInt();
        int Time = sc.nextInt();
        double SI = (Principal * rate * Time) /100.0;
        System.out.println("SI is:" + "Rupess " + SI);
        sc.close();
    }
}