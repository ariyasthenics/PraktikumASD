package Praktikum14;
import java.util.ArrayList;

public class DemoArrayList16 {
    public static void main(String[] args) {

        ArrayList<Customer16> customers = new ArrayList<>(2);

        Customer16 customer1 = new Customer16(1, "Zakia");
        Customer16 customer2 = new Customer16(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        customers.add(new Customer16(4, "Cica"));

        customers.add(2, new Customer16(100, "Rosa"));

        System.out.println(customers.indexOf(customer2));

        Customer16 customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        ArrayList<Customer16> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer16(201, "Della"));
        newCustomers.add(new Customer16(202, "Victor "));
        newCustomers.add(new Customer16(203, "Sarah"));

        customers.addAll(newCustomers);

        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        System.out.println(customers);
        
        for (Customer16 cust : customers) {
            System.out.println(cust.toString());
        }
        System.out.println(customers);
        
    }
}