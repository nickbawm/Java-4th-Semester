import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("1. Add  2. Subtract  3. Multiply  4. Divide");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Result = " + (a + b));
        } else if (choice == 2) {
            System.out.println("Result = " + (a - b));
        } else if (choice == 3) {
            System.out.println("Result = " + (a * b));
        } else if (choice == 4) {
            if (b != 0) {
                System.out.println("Result = " + (a / b));
            } else {
                System.out.println("Cannot divide by zero");
            }
        } else {
            System.out.println("Invalid choice");
        }
    }
}