abstract class Shape {
    protected String name;
    
    public Shape(String name) {
        this.name = name;
    }
    
    public abstract double calculateArea();
    
    public void display() {
        System.out.println("Shape: " + name);
        System.out.println("Area: " + String.format("%.2f", calculateArea()));
        System.out.println("------------------------");
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;
    
    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }
    
    public double calculateArea() {
        return length * width;
    }
}

class Triangle extends Shape {
    private double base;
    private double height;
    
    public Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }
    
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

public class PolymorphicShapeArray {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[5];
        
        shapes[0] = new Circle(5.0);
        shapes[1] = new Rectangle(4.0, 6.0);
        shapes[2] = new Triangle(3.0, 8.0);
        shapes[3] = new Circle(7.5);
        shapes[4] = new Rectangle(10.0, 5.0);
        
        System.out.println("=== POLYMORPHIC SHAPE ARRAY DEMONSTRATION ===\n");
        
        System.out.println("Processing all shapes polymorphically:\n");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("Shape " + (i + 1) + ":");
            shapes[i].display();
        }
        
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea();
        }
        
        System.out.println("Total area of all shapes: " + String.format("%.2f", totalArea));
        
        System.out.println("\n=== RUNTIME POLYMORPHISM ===");
        Shape dynamicShape;
        
        dynamicShape = new Circle(3.0);
        System.out.println("Dynamic shape is now a Circle:");
        dynamicShape.display();
        
        dynamicShape = new Rectangle(5.0, 5.0);
        System.out.println("Same reference, now pointing to Rectangle:");
        dynamicShape.display();
    }
}