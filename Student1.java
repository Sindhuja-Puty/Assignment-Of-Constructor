class Student {
    String name;
    int age;
    Student() {
        name = "John";
        age = 20;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Student1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
}
