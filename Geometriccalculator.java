interface Shape {
    double calculateArea();
}


class Circle implements Shape {

    
    private double radius;

    
    public Circle(double radius) {
        this.radius = radius;
    }

    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius; 
    }

    
    public double getRadius() {
        return radius;
    }
}


class Square implements Shape {

    
    private double side;

    
    public Square(double side) {
        this.side = side;
    }

    
    @Override
    public double calculateArea() {
        return side * side; 
    }

    
    public double getSide() {
        return side;
    }
}


public class Geometriccalculator {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   Geometric Shape Area Calculator");
        System.out.println("========================================");

        
        Shape s1 = new Circle(5.0);   
        Shape s2 = new Square(4.0);   
        Shape s3 = new Circle(7.5);   
        Shape s4 = new Square(6.0);   

        
        System.out.printf("Area of Circle  (radius = 5.0) : %.2f%n", s1.calculateArea());
        System.out.printf("Area of Square  (side   = 4.0) : %.2f%n", s2.calculateArea());
        System.out.printf("Area of Circle  (radius = 7.5) : %.2f%n", s3.calculateArea());
        System.out.printf("Area of Square  (side   = 6.0) : %.2f%n", s4.calculateArea());

        System.out.println("========================================");

        
        System.out.println("\nCalculating areas for all shapes:");
        Shape[] shapes = { s1, s2, s3, s4 };

        for (int i = 0; i < shapes.length; i++) {
            
            String shapeName = (shapes[i] instanceof Circle) ? "Circle" : "Square";
            System.out.printf("Shape %d (%s) Area: %.2f%n", (i + 1), shapeName, shapes[i].calculateArea());
        }

        System.out.println("========================================");
        System.out.println("Program completed successfully!");
    }
}