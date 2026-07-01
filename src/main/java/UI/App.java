package UI;

import model.Account;
import model.Customer;
import service.Bank;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void showMainMenu (){
        System.out.println("---JACK---BANK---");
        System.out.println("1. registrarse");
        System.out.println("2. iniciar sesion");
        System.out.println("3. mostrar customers");
        System.out.println("4. exit");
    }
    public static void showHandleAcountMenu (Customer currentCustomer){
        System.out.println("---------------------------");
        System.out.println("current customer: "+currentCustomer.getName());
        Account account = getActiveAccount(currentCustomer);
        System.out.println("current account: "+account);
        System.out.println("1. crear otra cuenta");
        System.out.println("2. depositar");
        System.out.println("3. extraer");
        System.out.println("4. transferir");
        System.out.println("5. cambiar de cuenta");
        System.out.println("6. mostrar cuentas");
        System.out.println("7. cerrar sesion");
    }

    public static void showCustomers(List<Customer> customers){
        System.out.println("Customers list: ");
        for (Customer c : customers){
            System.out.println(c);
        }
    }

    //metodo registrarse
    public static void createCustomer(Scanner input, Bank bank){

        System.out.println("Name:");
        String name = input.nextLine();

        System.out.println("Last name:");
        String lastName = input.nextLine();

        System.out.println("DNI:");
        String dni = input.nextLine();

        System.out.println("Password:");
        String password = input.nextLine();

        bank.registerCustomer(name, lastName, dni, password);
    }

    //inicio de sesion
    public static Customer login(Scanner input, Bank bank) {

        System.out.println("DNI:");
        String dni = input.nextLine();

        System.out.println("Password:");
        String password = input.nextLine();

        Customer customer = bank.login(dni, password);

        if (customer != null) {
            System.out.println("Login successful");
            return customer;
        } else {
            System.out.println("Invalid credentials");
            return null;
        }
    }

    //1 crear cuenta
    public static void createAccount(Bank bank, Customer currentCustomer){
        Account newAccount = new Account(bank.generateAccountNumber());
        currentCustomer.addAccount(newAccount);
        currentCustomer.setActiveAccountIndex(currentCustomer.getAccounts().size() - 1);
        System.out.println("nueva cuenta creada y seleccionada, num acount: "+newAccount.getAccountNumber());
    }

    //2. depositar
    public static void deposit(Scanner input, Account account){
        double amount = InputUtils.getDouble(input,"Amount to deposit:");
        account.deposit(amount);
        System.out.println("actual balance: " + account.getBalance());
    }

    //3. extraer
    public static void withdraw(Scanner input, Account account){
        double amount = InputUtils.getDouble(input,"Amount to withdraw:");
        account.withdraw(amount);
        System.out.println("actual balance: " + account.getBalance());
    }

    //4 transferir
    public static void transfer(Scanner input, Account accountFrom, Bank bank) {
        double amount = InputUtils.getDouble(input,"Amount to transfer:");

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (amount > accountFrom.getBalance()) {
            System.out.println("insuficient amount");
            return;
        }

        System.out.println("num account to transfer(6 digit number): ");
        String numAccountTo = input.nextLine();

        Account accountTo = bank.findAccountByNumber(numAccountTo);

        bank.transfer(accountFrom, accountTo, amount);
    }

    public static void changeAccount(Scanner input, Customer currentCustomer){
        currentCustomer.showAccounts();
        int index = InputUtils.getInt(input,"select account");
        currentCustomer.setActiveAccountIndex((index-1));
    }

    public static Account getActiveAccount(Customer currentCustomer) {
        return currentCustomer.getAccounts().get(currentCustomer.getActiveAccountIndex());
    }

    public static Customer handleAccountMenu(Customer currentCustomer, Scanner input, Bank bank) {

        Account activeAccount = getActiveAccount(currentCustomer);

        int option = InputUtils.getInt(input, "");
        switch (option) {
            case 1:
                createAccount(bank, currentCustomer);
                break;
            case 2:
                deposit(input, activeAccount);
                break;
            case 3:
                withdraw(input, activeAccount);
                break;
            case 4:
                transfer(input, activeAccount, bank);
                break;
            case 5:
                changeAccount(input, currentCustomer);
                break;
            case 6:
                currentCustomer.showAccounts();
                break;
            case 7:
                return null;
            default:
                System.out.println("invalid option");
        }
        return currentCustomer;
    }

    public static void run(Bank bank){
        Scanner input = new Scanner(System.in);
        Customer currentCustomer=null;
        boolean running=true;


        while (running) {

            if (currentCustomer == null) {
                showMainMenu();
                int option = InputUtils.getInt(input,"select 1-4: ");
                switch (option) {
                    case 1:
                        createCustomer(input, bank);
                        break;
                    case 2:
                        currentCustomer = login(input, bank);
                        break;
                    case 3:
                        bank.showCustomers();
                        break;
                    case 4:
                        running = false;
                        break;
                    default:
                        System.out.println("invalid option");
                }
            } else {
                showHandleAcountMenu(currentCustomer);
                currentCustomer = handleAccountMenu(currentCustomer, input, bank);
            }
        }
    }
}
