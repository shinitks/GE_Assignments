
interface Shape {

    double calculateArea();
}

class Circle implements Shape {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        double r = Math.PI *radius * radius;
        System.out.println("Area of circle with radius " +radius + " = " + r);
        return r;
    }
}

class Rectangle implements Shape {

    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public double calculateArea() {
        double a =length * width;
        System.out.println("Area of rectangle with legth,width= " + length+ ", " + width + " = " + a);
        return a;
    }
}

class Square implements Shape {

    private double length;

    public Square(double l) {
        this.length = l;
    }

    public double getRadius() {
        return length;
    }

    public void setRadius(double radius) {
        this.length = radius;
    }

    @Override
    public double calculateArea() {
        double r = length * length;
        System.out.println("Area of square with sides " + length + " = " + r);
        return r;
    }
}

public class Interfacedemo_example {

    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4, 6);
        Shape s3 = new Square(5);

        s1.calculateArea();
        s2.calculateArea();
        s3.calculateArea();

    }
}
