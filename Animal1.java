class Animal{
    String Name;

    Animal(String Name){
        this.Name = Name;
        System.out.println("Animal Constructor Called");
    }
}
class dog extends Animal{
    String breed;

    dog(String Name , String breed){
        super(Name);
        this.breed = breed;
        System.out.println("Dog Constructor Called");
    }
    void display(){
        System.out.println("Name: " +Name);
        System.out.println("Breed: " +breed);
    }
}
public class Animal1{
    public static void main(String[] args) {
        dog d = new dog("Jakulu", "Labrador");
        d.display();
    }
}
