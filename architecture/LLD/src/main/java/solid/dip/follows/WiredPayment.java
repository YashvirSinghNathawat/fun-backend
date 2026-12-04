package solid.dip.follows;

public class WiredPayment implements Payment{
    @Override 
    public void pay() {
        System.out.println("Payment through wired payment system");
    }
}
