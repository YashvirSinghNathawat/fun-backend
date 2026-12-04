package structural.decorator;

public class Margurita implements BasePizza{
    @Override 
    public String getDescription() {
        return "Margurita";
    }

    @Override
    public int getCost() {
        return 100;
    }
}
