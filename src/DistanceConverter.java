import java.util.Scanner; // Import Scanner class for input

public class DistanceConverter {

    public static void main(String[] args) {

        // Create Scanner object to take input from user
        Scanner input = new Scanner(System.in);

        // Variables to store distance values
        double kilometers;
        double meters;
        double centimeters;

        // Ask user to enter distance in kilometers
        System.out.print("Enter distance in km: ");

        // Read distance value
        kilometers = input.nextDouble();

        // Convert kilometers into meters
        // 1 km = 1000 meters
        meters = kilometers * 1000;

        // Convert meters into centimeters
        // 1 meter = 100 centimeters
        centimeters = meters * 100;

        // Display converted values
        System.out.println("Meters = " + meters);
        System.out.println("Centimeters = " + centimeters);

        // Close Scanner
        input.close();
    }
}