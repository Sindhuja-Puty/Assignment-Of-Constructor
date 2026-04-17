class Circle {
    double radius;
    Circle(double r) {
        radius = r;
    }
    double findArea() {
        return Math.PI * radius * radius;
    }
    double findCircumference() {
        return 2 * Math.PI * radius;
    }
}

public class Circle1 {
    public static void main(String[] args) {
        Circle c1 = new Circle(7);
        System.out.println("Radius: " + c1.radius);
        System.out.println("Area: " + c1.findArea());
        System.out.println("Circumference: " + c1.findCircumference());
    }
}
