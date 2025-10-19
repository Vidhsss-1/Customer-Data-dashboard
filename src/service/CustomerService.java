package service;

import model.Customer;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();
    private int idCounter = 1;

    // Add a new customer
    public void addCustomer(String name, String email, String phone, String status) {
        customers.add(new Customer(idCounter++, name, email, phone, status));
        System.out.println("Customer added successfully!\n");
    }

    // View all customers
    public void viewAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println(" No customers found.\n");
            return;
        }
        customers.forEach(System.out::println);
    }

    // Delete customer by ID
    public void deleteCustomer(int id) {
        boolean removed = customers.removeIf(c -> c.getId() == id);
        System.out.println(removed ? "Customer removed.\n" : " Customer not found.\n");
    }

    // Filter customers by status
    public void viewByStatus(String status) {
        List<Customer> filtered = customers.stream()
                .filter(c -> c.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());

        if (filtered.isEmpty())
            System.out.println("No customers found with status: " + status);
        else
            filtered.forEach(System.out::println);
    }

    // Auto follow-up reminder (simulated)
    public void scheduleFollowUps() {
        customers.stream()
                .filter(c -> c.getStatus().equalsIgnoreCase("Lead"))
                .forEach(c -> System.out.println("Follow-up scheduled for: " + c.getName() + " - " + c.getEmail()));
        System.out.println("Follow-ups scheduled for all active leads.\n");
    }

    // Generate summary report
    public void generateReport() {
        long active = customers.stream().filter(c -> c.getStatus().equalsIgnoreCase("Active")).count();
        long leads = customers.stream().filter(c -> c.getStatus().equalsIgnoreCase("Lead")).count();
        System.out.println("Total Customers: " + customers.size());
        System.out.println(" Active: " + active + " |  Leads: " + leads + "\n");
    }

    // Return customer list for saving
    public List<Customer> getAllCustomers() {
        return customers;
    }
}
