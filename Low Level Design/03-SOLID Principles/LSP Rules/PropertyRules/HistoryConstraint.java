// Subclass methods should not be allowed state changes that
// the base class never allowed.

class BankAccount{
    protected double balance;

    public BankAccount(double balance){
        if(balance < 0) throw new IllegalArgumentException("Balance cannot be negative");
        this.balance = balance; 
    }

    // History Constraint: withdraw should be allowed
    public void withdraw(double amount){
        if(balance < amount) throw new IllegalArgumentException("Insufficient Funds");
        balance -= amount;
        System.out.println("Amount withdrawn. New Balance: " + balance);
    }
}

class FixedDepositAccount extends BankAccount{
    public FixedDepositAccount(double balance){
        super(balance);
    }

    // LSP break! History constraint broken!
    // Parent class behavior changed: Now withdraw is not allowed.
    // This class will break client code that relies on withdraw.
    @Override
    public void withdraw(double balance){
        throw new RuntimeException("Withdraw not allowed in Fixed Deposit");
    }
}
public class HistoryConstraint {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount(1000);
        bankAccount.withdraw(1000);
    }    
}
