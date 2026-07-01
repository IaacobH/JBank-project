import database.SQLCustommerRepository;
import model.Customer;
import service.Bank;

import java.util.List;

public class Main {

    static void main(String[] args) {

        //cargar la base de datos para que los customer y accounts esten en memoria

        Bank bank = new Bank();

        List<Customer> customers = SQLCustommerRepository.findAll();

        bank.addCustomers(customers);


        UI.App.run(bank);
    }

}
