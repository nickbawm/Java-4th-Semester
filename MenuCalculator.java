import java.util.Scanner;

public class MenuCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Add 2.Sub 3.Mul 4.Div");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        switch (choice) {
            case 1: System.out.println("Result: " + (a + b)); break;
            case 2: System.out.println("Result: " + (a - b)); break;
            case 3: System.out.println("Result: " + (a * b)); break;
            case 4: System.out.println("Result: " + (b != 0 ? a / b : "Cannot divide by zero")); break;
            default: System.out.println("Invalid choice");
        }
    }
}
