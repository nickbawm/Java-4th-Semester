import mathops.MathHelper;
import stringops.StringHelper;

public class PackageDemo {
    public static void main(String[] args) {
        MathHelper m = new MathHelper();
        StringHelper s = new StringHelper();
        System.out.println("Square of 6: " + m.square(6));
        System.out.println("Uppercase: " + s.toUpper("java programming"));
    }
}
