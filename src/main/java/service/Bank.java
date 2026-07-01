package service;

import model.Account;
import model.Customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Bank {
    public enum Result{
        OK,
        DNI_REGISTRADO,
        ERROR
    }

    private ArrayList<Customer>customers=new ArrayList<>();
    private int nextAccountNumber = 1;


    public void addCustomers(List<Customer> customers){
        this.customers.addAll(customers);
    }

    public String generateAccountNumber() {
        return String.format("%06d", nextAccountNumber++);
    }

    public void showCustomers() {
        System.out.println("customers: ");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    public boolean dniExists(String dni) {
        for (Customer c : customers) {
            if (dni.equals(c.getDni())) {
                return true;
            }
        }
        return false;
    }

    public Result registerCustomer(String name, String lastName, String dni, String password) {
        if (dniExists(dni)) {
            System.out.println("el dni ya esta registrado");
            return Result.DNI_REGISTRADO;
        }

        Customer customer = new Customer(name, lastName, dni, password);

        int id = database.SQLCustommerRepository.addCustommer(customer);

//        if (id==-1){}
        customer.setId(id);
//        Account account = new Account(generateAccountNumber());
//        customer.addAccount(account);

        customers.add(customer);
        return Result.OK;
    }

    public Customer login(String dni, String password) {
        for (Customer c : customers) {
            if (c.getDni().equals(dni) && c.getPassWord().equals(password)) {
                return c;
            }
        }
        return null;
    }

    public Account findAccountByNumber(String number) {
        for (Customer c : customers) {
            for (Account a : c.getAccounts()) {
                if (a.getAccountNumber().equals(number)) {
                    return a;
                }
            }
        }
        return null;
    }

    public void transfer(Account from, Account to, double amount) {

        if (from == null || to == null) {
            System.out.println("Invalid accounts");
            return;
        }

        if (from == to){
            System.out.println("Cannot transfer to the same account");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (from.getBalance() < amount) {
            System.out.println("Insufficient funds");
            return;
        }

        from.withdraw(amount);
        to.deposit(amount);

        System.out.println("Transfer successful");
    }


}
