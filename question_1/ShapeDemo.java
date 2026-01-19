package question_1;

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[4];
        
        shapes[0] = new Rectangle(5.0, 3.0);
        shapes[1] = new Circle(4.0);
        shapes[2] = new Rectangle(2.5, 6.0);
        shapes[3] = new Circle(2.5);
        
        System.out.println("===_ Shape Information_===");
        for (Shape shape : shapes) {
            shape.displayShapeInfo();
            System.out.println();
        }
        
        System.out.println("===_Drawing Shapes_===");
        for (Shape shape : shapes) {
            if (shape instanceof Drawable) {
                ((Drawable) shape).draw();
            }
            System.out.println();
        }
    }
}
