import java.util.Scanner; // Import Scanner class for input

public class GroceryShop {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Constant discount rate (10%)
        final double DISCOUNT = 0.10;

        // Variables
        double item1, item2, item3;
        double total;
        double discountAmount;
        double finalAmount;

        // Read price of item 1
        System.out.print("Enter price of item 1: ");
        item1 = input.nextDouble();

        // Read price of item 2
        System.out.print("Enter price of item 2: ");
        item2 = input.nextDouble();

        // Read price of item 3
        System.out.print("Enter price of item 3: ");
        item3 = input.nextDouble();

        // Calculate total amount
        total = item1 + item2 + item3;

        // Calculate discount
        discountAmount = total * DISCOUNT;

        // Calculate final amount after discount
        finalAmount = total - discountAmount;

        // Display results
        System.out.println("Total = " + total);
        System.out.println("Discount = " + discountAmount);
        System.out.println("Final Amount = " + finalAmount);

        // Close Scanner
        input.close();
    }
}