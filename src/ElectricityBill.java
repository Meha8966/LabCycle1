import java.util.Scanner; // Import Scanner class for taking input

public class ElectricityBill {

    public static void main(String[] args) {

        // Create Scanner object to read data from keyboard
        Scanner input = new Scanner(System.in);

        // Constant electricity rate per unit
        final double RATE_PER_UNIT = 7.5;

        // Variable to store units consumed
        int units;

        // Variable to store calculated bill amount
        double billAmount;

        // Ask user to enter electricity units
        System.out.print("Enter units consumed: ");

        // Read integer value from user
        units = input.nextInt();

        // Calculate electricity bill
        // Formula: Bill = Units × Rate per Unit
        billAmount = units * RATE_PER_UNIT;

        // Display final bill
        System.out.println("Electricity Bill = " + billAmount);

        // Close Scanner
        input.close();
    }
}