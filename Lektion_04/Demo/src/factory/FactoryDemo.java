package factory;

public class FactoryDemo {

    public void demo() {

        ShapeFactory shapeFactory = new ShapeFactory();

        Shape s = shapeFactory.getShape(ShapeFactory.ShapeType.SQUARE);
        Shape r = shapeFactory.getShape(ShapeFactory.ShapeType.RECTANGLE);
        Shape c = shapeFactory.getShape(ShapeFactory.ShapeType.CIRCLE);

        s.draw();
        r.draw();
        c.draw();

    }

}
