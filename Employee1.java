class Employee {
    int id;
    String name;
    double salary;
    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class Employee1 {
    public static void main(String[] args) {
        Employee e1 = new Employee(1010, "Pranab", 65000);
        e1.display();
    }
}
