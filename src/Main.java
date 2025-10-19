import service.CustomerService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CustomerService service = new CustomerService();
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("=== CUSTOMER DATA DASHBOARD ===");

        do {
            System.out.println("""
                    1. Add Customer
                    2. View All Customers
                    3. View By Status
                    4. Delete Customer
                    5. Schedule Follow-ups
                    6. Generate Report
                    7. Exit
                    """);
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Status (Active/Lead/Inactive): ");
                    String status = sc.nextLine();
                    service.addCustomer(name, email, phone, status);
                }
                case 2 -> service.viewAllCustomers();
                case 3 -> {
                    System.out.print("Enter status: ");
                    String status = sc.nextLine();
                    service.viewByStatus(status);
                }
                case 4 -> {
                    System.out.print("Enter Customer ID to delete: ");
                    int id = sc.nextInt();
                    service.deleteCustomer(id);
                }
                case 5 -> service.scheduleFollowUps();
                case 6 -> service.generateReport();
                case 7 -> System.out.println(" Exiting dashboard...");
                default -> System.out.println(" Invalid choice. Try again!");
            }
        } while (choice != 7);

        sc.close();
    }
}
