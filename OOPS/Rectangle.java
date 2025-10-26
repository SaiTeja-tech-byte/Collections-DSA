package OOPS;
class Area {
    double length;
    double breadth;

    
    Area(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }


    public void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle = " + area);
    }
}


class Perimeter {
    double length;
    double breadth;

    
    Perimeter(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    
    public void calculatePerimeter() {
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle = " + perimeter);
    }
}


public class Rectangle {
    public static void main(String[] args) {
        double length = 8.0;
        double breadth = 4.0;


        Area area = new Area(length, breadth);
        Perimeter perimeter = new Perimeter(length, breadth);


        area.calculateArea();
        perimeter.calculatePerimeter();
    }
}
