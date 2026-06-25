import java.util.Scanner; // Import Scanner class for input

public class AgeCalcu{

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Variables to store years and age
        int currentYear;
        int birthYear;
        int age;

        // Read current year
        System.out.print("Enter current year: ");
        currentYear = input.nextInt();

        // Read birth year
        System.out.print("Enter birth year: ");
        birthYear = input.nextInt();

        // Calculate age using subtraction
        age = currentYear - birthYear;

        // Display age
        System.out.println("Age = " + age);

        // Close Scanner
        input.close();
    }
}