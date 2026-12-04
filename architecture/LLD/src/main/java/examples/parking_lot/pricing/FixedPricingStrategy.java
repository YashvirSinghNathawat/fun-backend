package examples.parking_lot.pricing;

import examples.parking_lot.entity.Ticket;

public class FixedPricingStrategy implements PricingStrategy{
    @Override
    public double calculate(Ticket ticket) {
        return 100;
    }
}
