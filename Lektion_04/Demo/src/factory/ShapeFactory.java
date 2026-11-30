package factory;

public class ShapeFactory {

    public Shape getShape(ShapeType type) {
        if (type == null) return null;

        return switch (type) {
            case SQUARE -> new Square();
            case RECTANGLE -> new Rectangle();
            case CIRCLE -> new Circle();
        };
    }

    public enum ShapeType {
        SQUARE,
        RECTANGLE,
        CIRCLE
    }

}
