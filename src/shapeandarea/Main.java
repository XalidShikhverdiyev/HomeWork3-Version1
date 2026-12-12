package shapeandarea;

public class Main {
    static void main() {
        System.out.println("====== Circle ======");
        Circle circle = new Circle(12);
        System.out.println(circle.calculateArea());

        System.out.println("====== Triangle ======");
        Triangle triangle = new Triangle(10 , 15);
        System.out.println(triangle.calculateArea());

        System.out.println("====== Rectangle ======");
        Rectangle rectangle = new Rectangle(40 , 2);
        System.out.println(rectangle.calculateArea());
    }


}
