import java.util.ArrayList;
import java.util.List;

interface DepositOnlyAccount{
    void deposit(double amount);
}

interface WithdrawalbleAccount extends DepositOnlyAccount{
    void withdraw(double amount);
}

class SavingsAccount implements WithdrawalbleAccount{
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

class CurrentAccount implements WithdrawalbleAccount{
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

class FixedTermAccount implements DepositOnlyAccount{
    private double balance;

    public FixedTermAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount + " in Fixed Term Account. New balance is: " + balance);
    }
}

class BankClient{
    private List<WithdrawalbleAccount> withdrawalbleAccounts;
    private List<DepositOnlyAccount> depositOnlyAccounts;

    public BankClient(List<WithdrawalbleAccount> withdrawalbleAccounts, 
                      List<DepositOnlyAccount> depositOnlyAccounts){
        this.withdrawalbleAccounts = withdrawalbleAccounts;
        this.depositOnlyAccounts = depositOnlyAccounts;
    }

    public void processTransactions(){
        for(WithdrawalbleAccount acc:withdrawalbleAccounts){
            acc.deposit(1000);
            acc.withdraw(500);
        }
        for(DepositOnlyAccount acc:depositOnlyAccounts){
            acc.deposit(2500);
        }
    }
}

public class LSPFollowed {
    public static void main(String[] args) {
        List<WithdrawalbleAccount> withdrawalbleAccounts = new ArrayList<>();
        withdrawalbleAccounts.add(new SavingsAccount());
        withdrawalbleAccounts.add(new CurrentAccount());

        List<DepositOnlyAccount> depositOnlyAccounts = new ArrayList<>();
        depositOnlyAccounts.add(new FixedTermAccount());

        BankClient client = new BankClient(withdrawalbleAccounts, depositOnlyAccounts);
        client.processTransactions();
    }    
}