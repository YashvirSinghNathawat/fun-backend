package solid.isp;

public interface RestaurantEmployee {
    void prepareFood();

    void serveFood();

    void decideMenu();

    void cleanTable();

    void takeOrder();
}
// Violates ISP implementors are forced to implement methods
