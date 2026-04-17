class Counter {
    static int count = 0;  
    int id;
    Counter() {
        count++;  
        id = count;
        System.out.println("Object " + id + " created");
    }
    static void displayCount() {
        System.out.println("Total objects created: " + count);
    }
}

public class Counter1 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        Counter.displayCount();
    }
}
