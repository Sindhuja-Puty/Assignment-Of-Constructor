class Rectangle{
    double length;
    double breath;
    Rectangle(double l, double b){
        length = l;
        breath = b;

    }
    Rectangle(double side){
        length = side;
        breath = side;
    }
    double findArea(){
        return length * breath;
    }
    void display(){
        System.out.println("Length :- " +length);
        System.out.println("Breath :- "+breath);
        System.out.println("Area :- " +findArea());
    }
}
public class Rectangle1{
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(20,10);
        Rectangle r2 = new Rectangle(20);
        System.out.println("Rectangle");
        r1.display();
        System.out.println("Square");
        r2.display();
    }
}
