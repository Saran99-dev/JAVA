
abstract class OnlinePayment {
    String payment;

    OnlinePayment(String payment) {
        this.payment = payment;
    }

    abstract void makepayment();
}

class UPI extends OnlinePayment {
    UPI() {
        super("UPI Payment");
    }

    @Override
    void makepayment() {
        System.out.println("Your payment: " + payment);
        System.out.println("Processing payment...");
        System.out.println("UPI Payment Successful!");
        System.out.println("--------------");
    }
}

class CreditCard extends OnlinePayment {
    CreditCard() {
        super("Credit Card Payment");
    }

    @Override
    void makepayment() {
        System.out.println("Your payment: " + payment);
        System.out.println("Processing payment...");
        System.out.println("Credit Card Payment Successful!");
        System.out.println("--------------");
    }
}

class NetBanking extends OnlinePayment {
    NetBanking() {
        super("Net Banking");
    }

    @Override
    void makepayment() {
        System.out.println("Your payment: " + payment);
        System.out.println("Processing payment...");
        System.out.println("Net Banking Successful!");
        System.out.println("--------------");
    }
}

public class paymentmethod {
    public static void main(String[] args) {

        OnlinePayment a = new UPI();
        OnlinePayment b = new CreditCard();
        OnlinePayment c = new NetBanking();

        a.makepayment();
        b.makepayment();
        c.makepayment();
    }
}

