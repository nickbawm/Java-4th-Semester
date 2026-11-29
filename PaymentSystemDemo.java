class Payment {
    void pay(double amount) {
        System.out.println("Processing payment of $" + amount);
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " using Credit/Debit Card.");
    }
}

class MobileBankingPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " via Mobile Banking.");
    }
}

public class PaymentSystemDemo {
    public static void main(String[] args) {
        Payment p1 = new CardPayment();
        Payment p2 = new MobileBankingPayment();
        p1.pay(500);
        p2.pay(300);
    }
}