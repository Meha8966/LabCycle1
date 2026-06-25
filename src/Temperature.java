import java.util.Scanner; // Import Scanner class for input

public class Temperature {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Variables to store temperature values
        double celsius;
        double fahrenheit;

        // Read temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        // Convert Celsius to Fahrenheit
        fahrenheit = (celsius * 9 / 5) + 32;

        // Display result
        System.out.println("Fahrenheit = " + fahrenheit);

        // Close Scanner
        input.close();
    }
}