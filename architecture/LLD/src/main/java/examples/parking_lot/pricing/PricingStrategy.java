package examples.parking_lot.pricing;

import examples.parking_lot.entity.Ticket;

public interface PricingStrategy {
    double calculate(Ticket ticket);
}
