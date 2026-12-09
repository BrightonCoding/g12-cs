package Bank;

public class BankAccount {

    private double balance;

    public BankAccount(){
        this(0.0);

    }

    public BankAccount(double initialBalance){
        balance = initialBalance;
    }

    public boolean withdraw(double cost, double balance){
        if (balance > cost){
            balance -= cost;
            return true;
        } else{
            return false;
        }
    }

    public double deposit(double depositAmount, double balance){
        balance += depositAmount;
    } 

    public boolean transfer(double transferAmount, BankAccount other){
        if (transferAmount<= balance){
            this.balance -= transferAmount;
            other.balance += transferAmount;
            return true;
        } else{
            return true;
        }
    }

    public double getBalance(){
        return balance;
    }

    
}
