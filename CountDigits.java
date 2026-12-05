import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = Math.abs(sc.nextInt());
        int count = (num == 0) ? 1 : 0;
        while (num > 0) {
            num /= 10;
            count++;
        }
        System.out.println("Total digits: " + count);
    }
}
