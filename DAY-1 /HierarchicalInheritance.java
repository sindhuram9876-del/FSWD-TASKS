
class Shape {
    void display() {
        System.out.println("This is a Shape");
    }
}

class Circle extends Shape {
    void circle() {
        System.out.println("This is a Circle");
    }
}

class Rectangle extends Shape {
    void rectangle() {
        System.out.println("This is a Rectangle");
    }
}

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.display();
        c.circle();

        Rectangle r = new Rectangle();
        r.display();
        r.rectangle();
    }
}
