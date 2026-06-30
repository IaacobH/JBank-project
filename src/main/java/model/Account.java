package model;

public class Account {

    private String accountNumber;
    private double balance;


    public Account(String numAccount) {
        this.accountNumber = numAccount;
        this.balance = 0;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double deposit(double amount) {
        if (amount >= 0) {
            balance += amount;
        }else{
            System.out.println("invalid amount");
        }
        return balance;
    }

    public double withdraw(double amount){
        if(amount > balance){
            System.out.println("insuficient money");
            return balance;
        } else if (amount<=0) {
            System.out.println("enter a valid amount");
            return balance;
        } else{
            return balance-=amount;
        }
    }

    public double transfer(double amount){
        return balance-=amount;
    }


    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                '}';
    }
}
