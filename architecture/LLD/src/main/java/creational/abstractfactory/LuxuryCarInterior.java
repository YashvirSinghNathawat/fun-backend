package creational.abstractfactory;

public class LuxuryCarInterior implements CarInterior{
    @Override
    public void addInteriorComponents() {
        System.out.println("Adding basic interior components for Luxury Car.");
    } 
}
