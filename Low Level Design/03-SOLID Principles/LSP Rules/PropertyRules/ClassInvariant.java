// Class Invariant of a parent class Object should not be broken by child class Object.
// Hence child class can either maintain or strengthen the invariant but never narrows it down.

// Invariant: Balance cannot be negative
class BankAccount{
    protected double balance;

    public BankAccount(double balance){
        if(balance < 0) throw new IllegalArgumentException("Balance cannot be negative");
        this.balance = balance;
    }

    public void withdraw(double amount){
        if(balance < amount) throw new IllegalArgumentException("Insufficient Funds");
        balance -= amount;
        System.out.println("Amount withdrawn. New Balance: " + balance);
    }
}

// Breaks invariant: Should not be allowed.
class CheatAccount extends BankAccount{
    public CheatAccount(double balance){
        super(balance);
    }

    @Override
    public void withdraw(double amount){
        balance -= amount;  // LSP break! Negative balance allowed
        System.out.println("Amount withdrawn. New Balance: " + balance);
    }
}

public class ClassInvariant{
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount(1000);
        bankAccount.withdraw(1000);
        // BankAccount cheatAccount = new CheatAccount(1000);
        // cheatAccount.withdraw(2000);
    }
}