import java.util.Scanner; // Import Scanner class for taking input

public class StudentMarkCal{

    public static void main(String[] args) {

        // Create Scanner object to read values from keyboard
        Scanner input = new Scanner(System.in);

        // Declare variables to store marks
        int mark1, mark2, mark3;

        // Variable to store total marks
        int total;

        // Variable to store average value
        double average;

        // Ask and read first mark
        System.out.print("Enter mark 1: ");
        mark1 = input.nextInt();

        // Ask and read second mark
        System.out.print("Enter mark 2: ");
        mark2 = input.nextInt();

        // Ask and read third mark
        System.out.print("Enter mark 3: ");
        mark3 = input.nextInt();

        // Calculate total marks
        // Formula: total = mark1 + mark2 + mark3
        total = mark1 + mark2 + mark3;

        // Calculate average marks
        // 3.0 is used to get decimal result
        average = total / 3.0;

        // Display total and average
        System.out.println("Total = " + total);
        System.out.println("Average = " + average);

        // Check average value using if-else
        if (average >= 50)
            System.out.println("Above 50 average");
        else
            System.out.println("Below 50 average");

        // Close Scanner
        input.close();
    }
}