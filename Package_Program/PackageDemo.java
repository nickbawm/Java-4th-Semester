import mathops.MathOperations;
import stringops.StringOperations;

public class PackageDemo {
    public static void main(String[] args) {
        MathOperations m = new MathOperations();
        StringOperations s = new StringOperations();

        System.out.println("Sum = " + m.add(12, 8));
        System.out.println("Upper = " + s.toUpper("java programming"));
    }
}
