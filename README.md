Customer Data Dashboard

A CLI-based Customer Management Dashboard in Java that allows you to add, view, delete, and generate reports for customers, with CSV-based data persistence between sessions.

Features

Add new customers with Name, Email, Phone, Status.

View all customers in a neat list.

Delete customers by ID.

Schedule follow-ups and track last contact date.

Generate reports in CSV format.

Persistent storage using data/customers.txt.

Modular code structure using OOP principles:

model/ – Customer data class

service/ – Business logic and operations

util/ – Data management (save/load CSV)

Main.java – Program entry point

Folder Structure
CustomerDataDashboard/
├── src/
│   ├── model/Customer.java
│   ├── service/CustomerService.java
│   ├── util/DataManager.java
│   └── Main.java
├── data/customers.txt
└── README.md

Setup & Run

Clone the repository:

git clone https://github.com/<your-username>/<repo-name>.git
cd CustomerDataDashboard


Compile all Java files:

javac src/model/Customer.java src/service/CustomerService.java src/util/DataManager.java src/Main.java


Run the program:

java -cp src Main


Use the CLI menu:

=== CUSTOMER DATA DASHBOARD ===
1. Add Customer
2. View All Customers
3. View By Status
4. Delete Customer
5. Schedule Follow-ups
6. Generate Report
7. Exit


Exit (Option 7) to save customer data to data/customers.txt.

Re-run program → previously added customers will be loaded automatically.

Sample Output

Adding a Customer:

Enter choice: 1
Name: Aman Gupta
Email: aman@gmail.com
Phone: 9876543210
Status: Lead
Customer added successfully!


Viewing All Customers (Option 2):

ID | Name       | Email           | Phone       | Status | LastContact
1  | Aman Gupta | aman@gmail.com  | 9876543210  | Lead   | 2025-10-19T11:45:12.245


customers.txt content after exit:

ID,Name,Email,Phone,Status,LastContact
1,Aman Gupta,aman@gmail.com,9876543210,Lead,2025-10-19T11:45:12.245

Technologies Used

Java (OOP, Classes, Lists)

File I/O (BufferedReader / BufferedWriter)

CSV Data Persistence

CLI-based Interface

Git & GitHub for version control

Skills Demonstrated

Integrate with SQLite/MySQL for database persistence instead of CSV.
Implement unit tests for services to demonstrate testing skills.

Export reports in Excel or PDF format.
Schedule automatic reminders for follow-ups.

Implement GUI interface using Java Swing or JavaFX.
Add search and filter functionality by name, email, or status.


File Handling and Data Persistence

Future Additions

Version Control with Git & GitHub
CLI Interface Design
Modular Project Structure
Object-Oriented Programming (OOP)
