package structural.decorator;

public class Farmhouse implements BasePizza {
    @Override
    public String getDescription() {
        return "Farmhouse Pizza";
    }

    @Override
    public int getCost() {
        return 200;
    }
}
