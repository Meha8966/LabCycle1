import java.util.Scanner; // Import Scanner class for input

public class RestaurantBill {

    public static void main(String[] args) {

        // Create Scanner object to take input from user
        Scanner input = new Scanner(System.in);

        // Constant GST rate = 5%
        final double GST_RATE = 0.05;

        // Constant service charge rate = 10%
        final double SERVICE_RATE = 0.10;

        // Variables to store values
        double foodCost;
        double gst;
        double serviceCharge;
        double total;

        // Ask user to enter food cost
        System.out.print("Enter food cost: ");

        // Read food cost
        foodCost = input.nextDouble();

        // Calculate GST amount
        // GST = Food cost × 5%
        gst = foodCost * GST_RATE;

        // Calculate service charge
        // Service charge = Food cost × 10%
        serviceCharge = foodCost * SERVICE_RATE;

        // Calculate final bill
        // Total = Food cost + GST + Service charge
        total = foodCost + gst + serviceCharge;

        // Display bill details
        System.out.println("GST = " + gst);
        System.out.println("Service Charge = " + serviceCharge);
        System.out.println("Final Bill = " + total);

        // Close Scanner
        input.close();
    }
}