import java.util.Scanner; // Import Scanner class for input

public class SimpleIntrest {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Default rate of interest (5%)
        final double DEFAULT_RATE = 5.0;

        // Variables
        double principal;
        double rate;
        double time;
        double SI;

        // Read principal amount
        System.out.print("Enter Principal Amount: ");
        principal = input.nextDouble();

        // Ask user whether rate is available
        System.out.print("Enter Rate of Interest (enter 0 for default rate): ");
        rate = input.nextDouble();

        // If rate is not given, use default rate
        if (rate == 0) {
            rate = DEFAULT_RATE;
        }

        // Read time
        System.out.print("Enter Time (Years): ");
        time = input.nextDouble();

        // Calculate Simple Interest
        // SI = (P × R × T) / 100
        SI = (principal * rate * time) / 100;

        // Display result
        System.out.println("Interest = " + SI);

        // Close Scanner
        input.close();
    }
}