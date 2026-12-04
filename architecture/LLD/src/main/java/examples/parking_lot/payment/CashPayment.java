package examples.parking_lot.payment;

public class CashPayment implements PaymentStrategy{
    @Override
    public boolean pay(double amount) {
        System.out.println("Cash paid: " + amount);
        return true;
    }
}
