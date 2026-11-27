abstract class Shape {
    abstract double area();
}

class Rectangle extends Shape {
    private double width;
    private double height;


    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override 
    double area() {
        return  width * height;
    }
}

class Square extends Shape {
    private double side;

    Square(double side) {
        this.side = side;
    }
    @Override 
    double area() {
        return  side * side;
    }
}

public class Main {
       static void printArea(Shape shape) {
        System.out.println("Area: " + shape.area());
       }

       public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(10, 5);
        Square square = new Square(5);

        printArea(rectangle);
        printArea(square);
       }
}