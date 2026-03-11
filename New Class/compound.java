
import java.util.* ;
import java.util.Scanner;

public class compound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principle amount");
        double p = sc.nextDouble();
        System.out.println("Enter the rate of interest");
        double r = sc.nextDouble();
        System.out.println("Enter the time in years");
        double t = sc.nextDouble();
        System.out.println("Enter the number of times interest is compounded per year");
        double n = sc.nextDouble();

        double amount = p * Math.pow(1 + (r / (n * 100)), n * t);
        System.out.printf("The compound interest is: %.2f", amount - p);
    }
}