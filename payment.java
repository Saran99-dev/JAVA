class Payment {
    void pay(String mode, double amount) {
        System.out.println("Paying:" + amount + "via" + mode);
    }
}

class UpiPayment extends Payment {
    @Override
    void pay(String mode, double amount) {
        System.out.println("zero-fee UPI" + amount + "mode");
    }
}

class Main {
    public static void main(String[] args) {
        Payment p = new UpiPayment(); //payment is reference object
        p.pay("Gpay", 1200.50);
    }
}