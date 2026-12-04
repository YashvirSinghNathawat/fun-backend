package examples.parking_lot.parkinglot;

import examples.parking_lot.entity.Ticket;
import examples.parking_lot.payment.PaymentStrategy;
import examples.parking_lot.pricing.PricingStrategy;

public class ExitGate {
    private final PricingStrategy pricingStrategy;

    public ExitGate(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    void completeExit(ParkingBuilding building, Ticket ticket, PaymentStrategy strategy) {
        double amount = calculatePrice(ticket);
        boolean success = strategy.pay(amount);
        if (!success) {
            throw new RuntimeException("Payment failed. Exit denied.");
        }
        building.release(ticket);
        System.out.println("Exit successful. Gate opened.");
    }

    private double calculatePrice(Ticket ticket) {
        return pricingStrategy.calculate(ticket);
    }
}
