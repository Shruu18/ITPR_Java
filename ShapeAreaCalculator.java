abstract class Shape {
    // Abstract method to calculate area
    abstract double calculateArea();
}

// Subclass for Circle
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Subclass for Rectangle (renamed to avoid java.awt.Rectangle conflict)
class MyRectangle extends Shape {
    double length;
    double width;

    MyRectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea() {
        return length * width;
    }
}

public class ShapeAreaCalculator {
    public static void main(String[] args) {
        // Create objects
        Circle circle = new Circle(5);                 // radius = 5
        MyRectangle rectangle = new MyRectangle(4, 6); // length = 4, width = 6

        // Print areas
        System.out.println("Area of Circle: " + circle.calculateArea());
        System.out.println("Area of Rectangle: " + rectangle.calculateArea());
    }
}