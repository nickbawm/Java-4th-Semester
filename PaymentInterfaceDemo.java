interface PaymentGateway {
    void makePayment(double amount);
}

class CreditCard implements PaymentGateway {
    @Override
    public void makePayment(double amount) {
        System.out.println("Payment of " + amount + " made via Credit Card.");
    }
}

class MobileBanking implements PaymentGateway {
    @Override
    public void makePayment(double amount) {
        System.out.println("Payment of " + amount + " made via Mobile Banking.");
    }
}

public class PaymentInterfaceDemo {
    public static void main(String[] args) {
        PaymentGateway pg1 = new CreditCard();
        PaymentGateway pg2 = new MobileBanking();

        pg1.makePayment(1200);
        pg2.makePayment(850);
    }
}