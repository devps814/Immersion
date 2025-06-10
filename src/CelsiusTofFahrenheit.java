import java.util.Scanner;

public class CelsiusTofFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the temperature");
        float temperature = sc.nextFloat();
        float celsius = temperature - 32;
        float fahrenheit = (celsius * 9/5) + 32;
        System.out.println(fahrenheit);
    }
}
