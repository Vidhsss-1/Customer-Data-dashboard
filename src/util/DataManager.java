package util;

import model.Customer;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String FILE_PATH = "data/customers.txt";
    private static final String HEADER = "ID,Name,Email,Phone,Status,LastContact";

    // Save customers to CSV file
    public static void saveCustomers(List<Customer> customers) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(HEADER);
            writer.newLine();

            for (Customer c : customers) {
                writer.write(c.getId() + "," +
                        c.getName() + "," +
                        c.getEmail() + "," +
                        c.getPhone() + "," +
                        c.getStatus() + "," +
                        c.getLastContact());
                writer.newLine();
            }

            System.out.println("Data saved successfully in CSV format!\n");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load customers from CSV file
    public static List<Customer> loadCustomers() {
        List<Customer> customers = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            System.out.println("No previous data found. Starting fresh.\n");
            return customers;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            boolean skipHeader = true;

            while ((line = reader.readLine()) != null) {
                if (skipHeader) {
                    skipHeader = false;
                    continue;
                } // skip header line

                String[] parts = line.split(",");
                if (parts.length < 6)
                    continue; // skip invalid lines

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String email = parts[2].trim();
                    String phone = parts[3].trim();
                    String status = parts[4].trim();

                    Customer c = new Customer(id, name, email, phone, status);
                    customers.add(c);
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid entry: " + line);
                }
            }

            System.out.println("Customer data loaded from CSV.\n");
        } catch (IOException e) {
            System.out.println("Error reading data: " + e.getMessage());
        }

        return customers;
    }
}
