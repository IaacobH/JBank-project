package model;

import java.util.ArrayList;

public class Customer {

    private int id;
    private String name;
    private String lastName;
    private String dni;
    private String passWord;
    private ArrayList<Account> accounts;
    private int activeAccountIndex = 0;

    public Customer(String name,String lastName,String dni,String passWord){
        this.name=name;
        this.lastName=lastName;
        this.dni=dni;
        this.passWord=passWord;
        this.accounts = new ArrayList<>();
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getDni() {
        return dni;
    }

    public String getPassWord() {
        return passWord;
    }

    public String getLastName() {
        return lastName;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public int getActiveAccountIndex() {
        return activeAccountIndex;
    }

    public void setActiveAccountIndex(int index) {
        if (index >= 0 && index < accounts.size()) {
            this.activeAccountIndex = index;
        } else {
            System.out.println("Invalid account index");
        }
    }

    public void showAccounts() {
        System.out.println("Accounts of " + name + ":");

        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i+1)+ ". " + accounts.get(i));
        }
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dni='" + dni + '\'' +
                ", passWord='" + passWord + '\'' +
                ", accounts=" + accounts +
                '}';
    }
    //guarda datos personales
    //guarda cuentas

}
