import java.util.Scanner; // Import Scanner class for input

public class MobileData {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Constant data limit
        final double DATA_LIMIT = 30.0;

        // Variables
        double usedData;//Stores how much data the user used.
        double remainingData;//Stores remaining data after calculation.

        // Read data used in GB
        System.out.print("Enter data used (GB): ");
        usedData = input.nextDouble();

        // Calculate remaining data
        remainingData = DATA_LIMIT - usedData;

        // Display results
        System.out.println("Used: " + usedData + " GB");
        System.out.println("Remaining: " + remainingData + " GB");

        // Close Scanner
        input.close();
    }
}