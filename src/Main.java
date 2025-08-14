import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // clear invalid input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Position: ");
                        String position = sc.nextLine();
                        System.out.print("Salary: ");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Invalid salary! Please enter a number.");
                            sc.nextLine();
                            break;
                        }
                        double salary = sc.nextDouble();
                        dao.addEmployee(new Employee(name, position, salary));
                        System.out.println("✅ Employee added.");
                        break;

                    case 2:
    List<Employee> list = dao.getAllEmployees();
    if (list.isEmpty()) {
        System.out.println("⚠ No employees found.");
    } else {
        System.out.println("\nID | Name | Position | Salary");
        System.out.println("--------------------------------------");
        for (Employee e : list) {
            System.out.println(e); // This now calls toString()
        }
    }
    break;
  

                    case 3:
                        System.out.print("ID to update: ");
                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid ID!");
                            sc.nextLine();
                            break;
                        }
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String uname = sc.nextLine();
                        System.out.print("New Position: ");
                        String uposition = sc.nextLine();
                        System.out.print("New Salary: ");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Invalid salary!");
                            sc.nextLine();
                            break;
                        }
                        double usalary = sc.nextDouble();
                        dao.updateEmployee(new Employee(uid, uname, uposition, usalary));
                        System.out.println("✅ Updated successfully.");
                        break;

                    case 4:
                        System.out.print("ID to delete: ");
                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid ID!");
                            sc.nextLine();
                            break;
                        }
                        int did = sc.nextInt();
                        dao.deleteEmployee(did);
                        System.out.println("✅ Deleted successfully.");
                        break;

                    case 5:
                        System.out.println("👋 Exiting...");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("⚠ Invalid choice. Please select 1-5.");
                }
            } catch (SQLException e) {
                System.err.println("Database error: " + e.getMessage());
            }
        }
    }
}
