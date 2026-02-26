import java.util.Scanner;

public class OddEvenCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int evenCount = 0;
        int oddCount = 0;
        int number;

        System.out.println("Enter numbers (enter -1 to stop):");

        while (true) {
            number = sc.nextInt();

            if (number == -1) {  // Terminate loop
                break;
            }

            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Total even numbers: " + evenCount);
        System.out.println("Total odd numbers: " + oddCount);

        sc.close();
    }
}