package creational.factory;

public class CircleCreator extends ShapeFactory{
    @Override
    public Shape createShape() {
        return new Circle();
    }
}
