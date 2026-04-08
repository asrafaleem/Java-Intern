import java.util.*;

class TransportEmployeeManagement {

    static ArrayList<Employee> empList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Employee
    public static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Role (Driver/Clerk/Manager): ");
        String role = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, role, dept, salary);
        empList.add(emp);

        System.out.println("✅ Employee Added Successfully!");
    }

    // View Employees
    public static void viewEmployees() {

        if (empList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        for (Employee emp : empList) {
            emp.displayEmployee();
        }
    }

    // Search Employee
    public static void searchEmployee() {

        System.out.print("Enter Employee ID to Search: ");
        int id = sc.nextInt();

        for (Employee emp : empList) {

            if (emp.getEmpId() == id) {
                emp.displayEmployee();
                return;
            }
        }

        System.out.println("❌ Employee Not Found.");
    }

    // Update Employee
    public static void updateEmployee() {

        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Employee emp : empList) {

            if (emp.getEmpId() == id) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Role: ");
                String role = sc.nextLine();

                System.out.print("Enter New Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                emp.setName(name);
                emp.setRole(role);
                emp.setDepartment(dept);
                emp.setSalary(salary);

                System.out.println("✅ Employee Updated!");
                return;
            }
        }

        System.out.println("❌ Employee Not Found.");
    }

    // Delete Employee
    public static void deleteEmployee() {

        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();

        Iterator<Employee> it = empList.iterator();

        while (it.hasNext()) {

            Employee emp = it.next();

            if (emp.getEmpId() == id) {
                it.remove();
                System.out.println("✅ Employee Deleted!");
                return;
            }
        }

        System.out.println("❌ Employee Not Found.");
    }

    // Main Menu
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n🚍 Transport Office Employee Management");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);
    }
}