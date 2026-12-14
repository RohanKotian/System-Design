import java.util.ArrayList;
import java.util.List;

interface Account{
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingsAccount implements Account{
    private double balance;

    public SavingsAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount + " in Savings Account. New balance is: " + balance);
    }

    @Override
    public void withdraw(double amount){
        if(balance >= amount){
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " in Savings Account. New balance is: " + balance);
        }
        else{
            System.out.println("Insufficient funds in the Savings Account!");
        }
    }
}

class CurrentAccount implements Account{
    private double balance;

    public CurrentAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount + " in Current Account. New balance is: " + balance);
    }

    @Override
    public void withdraw(double amount){
        if(balance >= amount){
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " in Current Account. New balance is: " + balance);
        }
        else{
            System.out.println("Insufficient funds in the Current Account!");
        }
    }
}

class FixedTermAccount implements Account{
    private double balance;

    public FixedTermAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount + " in Fixed Term Account. New balance is: " + balance);
    }

    @Override
    public void withdraw(double amount){
        throw new UnsupportedOperationException("Withdrawal is not allowed in Fixed Term Accout!");
    }
}

class BankClient{
    private List<Account> accounts;

    public BankClient(List<Account> accounts){
        this.accounts = accounts;
    }

    public void processTransactions(){
        for(Account acc:accounts){
            acc.deposit(1000);

            if(acc instanceof FixedTermAccount){
                System.out.println("Skipping withdrawal for Fixed Term Account");
            }
            else{
                try{    
                    acc.withdraw(500);
                }
                catch(UnsupportedOperationException e){
                    System.out.println("Exception: " + e.getMessage());
                }
            }
        }
    }
}

public class LSPFollowedIncorrectly {
    public static void main(String[] args) {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new SavingsAccount());
        accounts.add(new CurrentAccount());
        accounts.add(new FixedTermAccount());

        BankClient client = new BankClient(accounts);
        client.processTransactions();
    }    
}