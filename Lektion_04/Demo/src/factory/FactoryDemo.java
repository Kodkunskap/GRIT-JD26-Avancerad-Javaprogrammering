package factory;

public class FactoryDemo {

    public void demo() {

        Shape s = new Square();
        Shape r = new Rectangle();
        Shape c = new Circle();

        s.draw();
        r.draw();
        c.draw();

        ShapeFactory.ShapeType shapeType;




    }

}
