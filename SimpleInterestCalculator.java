import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter principal amount (P): ");
        double principal = sc.nextDouble();

        System.out.print("Enter time in years (T): ");
        double time = sc.nextDouble();

        double rate;

        // Determine interest rate based on principal
        if (principal > 10000) {
            rate = 10.0;
        } else if (principal >= 5000) {
            rate = 8.0;
        } else {
            rate = 5.0;
        }

        // Calculate simple interest
        double simpleInterest = (principal * rate * time) / 100;

        // Display results
        System.out.println("Principal: " + principal);
        System.out.println("Time (years): " + time);
        System.out.println("Interest Rate: " + rate + "%");
        System.out.println("Simple Interest: " + simpleInterest);

        sc.close();
    }
}