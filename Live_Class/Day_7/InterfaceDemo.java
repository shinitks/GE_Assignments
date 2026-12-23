
interface PaymentMethod {

    boolean pay(double amount);
}

class UpiPayment implements PaymentMethod {

    private final String upild;

    UpiPayment(String upild) {
        this.upild = upild;
    }

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Upi" + " with Upi Id" + upild);
        return true;
    }
}

class CardPayment implements PaymentMethod {

    private String lastFourDigits;

    CardPayment(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Card" + " with Card having last 4 digit " + lastFourDigits);
        return true;
    }
}

class CashOnDelivery implements PaymentMethod {

    public boolean pay(double amount) {
        System.out.println("Paid Rs " + amount + " via Cash");
        return true;
    }
}

class Checkout {

    void placeOrder(double total, PaymentMethod method) {
        if (method.pay(total)) {
            System.out.println("Order confirmed!");
        }
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {
        Checkout chkt = new Checkout();
        chkt.placeOrder(234.0, new UpiPayment("Shinit@okaxis"));
        chkt.placeOrder(2123.0, new CardPayment("5567"));
        chkt.placeOrder(431.0, new CashOnDelivery());
    }
}
