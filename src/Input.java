import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        // Instantiate the Scanner object
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        // Invoke an instance method
        String name = scanner.nextLine();

        System.out.println("Hello, " + name + "!");
    }
}
