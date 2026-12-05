interface Payable {
    void processPayment(double amount);
}

class CreditCard implements Payable {
    public void processPayment(double amount) {
        System.out.println("Paid BDT " + amount + " using Credit Card.");
    }
}

class MobileBanking implements Payable {
    public void processPayment(double amount) {
        System.out.println("Paid BDT " + amount + " using Mobile Banking.");
    }
}

public class PaymentInterfaceDemo {
    public static void main(String[] args) {
        Payable card = new CreditCard();
        Payable mobile = new MobileBanking();
        card.processPayment(2500);
        mobile.processPayment(1500);
    }
}
