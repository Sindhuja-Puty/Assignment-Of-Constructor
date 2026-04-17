class person{
    String name;
    int age;
    String city;

    person(){
        this("Unknown", 0 , "Not Specified");
    }
    person(String name){
        this(name , 0 , "Not Specified");
    }
    person(String name, int age){
        this(name,age,"Not Specified");
    }
    person(String name, int age, String city){
        this.name = name;
        this.age = age;
        this.city = city;
    }
    void display(){
        System.out.println("Name :- " +name);
        System.out.println("Age :- " +age);
        System.out.println("City :- " +city);
    }
}
public class Person1{
    public static void main(String[] args) {
        person p1 = new person();
        person p2 = new person("Sindhuja");
        person p3 = new person("Pranay",25);
        person p4 = new person("Sukanya",23,"Delhi");

        p1.display();
        p2.display();
        p3.display();
        p4.display();
    }
}
