import java.util.Scanner; // Import Scanner class for input

public class TravelCost{

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Variables
        double distance;
        double mileage;
        double petrolPrice;
        double fuelNeeded;
        double cost;

        // Read distance in kilometers
        System.out.print("Enter distance (km): ");
        distance = input.nextDouble();

        // Read mileage in km per litre
        System.out.print("Enter mileage (km/l): ");
        mileage = input.nextDouble();

        // Read petrol price per litre
        System.out.print("Enter petrol price per litre: ");
        petrolPrice = input.nextDouble();

        // Calculate fuel needed
        fuelNeeded = distance / mileage;

        // Calculate travel cost
        cost = fuelNeeded * petrolPrice;

        // Display results
        System.out.println("Fuel Needed = " + fuelNeeded + " litres");
        System.out.println("Cost = " + cost);

        // Close Scanner
        input.close();
    }
}