class BankAccount {
    int accountNumber;
    String name;
    double balance;
    BankAccount(int accNo, String n, double bal) {
        accountNumber = accNo;
        name = n;
        balance = bal;
    }
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    void display() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Final Balance: " + balance);
    }
}
public class BankAccount1 {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(101, "Rahul", 5000);
        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.withdraw(7000); 
        acc1.display();
    }
}
