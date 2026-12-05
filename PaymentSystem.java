class Payment {
    void pay(double amount) {
        System.out.println("Processing payment of " + amount);
    }
}

class CashPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " via Cash.");
    }
}

class CardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " via Credit/Debit Card.");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment p1 = new CashPayment();
        Payment p2 = new CardPayment();
        p1.pay(500);
        p2.pay(1200);
    }
}










