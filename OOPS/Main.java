package OOPS;

    

// Abstract class
abstract class Shape {
    abstract void draw(); // Abstract method

    void display() { // Concrete method
        System.out.println("This is a shape.");
    }
}

// Subclass
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Shape s = new Circle(); // Polymorphism
        s.draw();     // Output: Drawing a circle
        s.display();  // Output: This is a shape.
    }
}

