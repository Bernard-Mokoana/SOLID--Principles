abstract class  Payment {
    abstract void pay(double amount);
}

class CreditCard extends Payment {
    @Override 
    void pay(double amount) {
        System.out.println("Paid by credit card: " + amount);
    }
}

class Paypal extends Payment {
    @Override 
    void pay(double amount) {
        System.out.println("Paid by Paypal: " + amount);
    }
}

public class Main {
    static void ProcessPayment(Payment payment, double amount) {
        payment.pay(amount);
    }    

    public static void main(String[] args) {
        CreditCard card = new CreditCard();
        Paypal paypal = new Paypal();

        ProcessPayment(paypal, 100);
        ProcessPayment(paypal, 200);
    }
}