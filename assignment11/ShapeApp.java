package assignment11;


/**
 * Write a description of class ShapeApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ShapeApp
{
    public static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle(10, 5);
        shapes[1] = new Circle(7);

        for (Shape shape : shapes) {
            shape.displayShapeInfo();
            System.out.println("Area: " + shape.calculateArea());
            System.out.println("Perimeter: " + shape.calculatePerimeter());
            shape.draw();
        }
    }
}