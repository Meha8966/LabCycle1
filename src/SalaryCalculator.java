import java.util.Scanner; // Import Scanner class for input

public class SalaryCalculator {

    public static void main(String[] args) {

        // Create Scanner object to get input from user
        Scanner input = new Scanner(System.in);

        // Constant DA rate = 20%
        final double DA_RATE = 0.20;

        // Constant HRA rate = 10%
        final double HRA_RATE = 0.10;

        // Variables to store salary details
        double basicSalary;
        double da;
        double hra;
        double grossSalary;

        // Ask user to enter basic salary
        System.out.print("Enter basic salary: ");

        // Read basic salary from user
        basicSalary = input.nextDouble();

        // Calculate Dearness Allowance (DA)
        // DA = Basic Salary × 20%
        da = basicSalary * DA_RATE;

        // Calculate House Rent Allowance (HRA)
        // HRA = Basic Salary × 10%
        hra = basicSalary * HRA_RATE;

        // Calculate Gross Salary
        // Gross Salary = Basic + DA + HRA
        grossSalary = basicSalary + da + hra;

        // Display salary details
        System.out.println("DA = " + da);
        System.out.println("HRA = " + hra);
        System.out.println("Gross Salary = " + grossSalary);

        // Close Scanner
        input.close();
    }
}