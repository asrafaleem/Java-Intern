class Employee {
    private int empId;
    private String name;
    private String role;
    private String department;
    private double salary;

    public Employee(int empId, String name, String role,
                    String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.role = role;
        this.department = department;
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void displayEmployee() {
        System.out.println("--------------------------------");
        System.out.println("Employee ID : " + empId);
        System.out.println("Name        : " + name);
        System.out.println("Role        : " + role);
        System.out.println("Department  : " + department);
        System.out.println("Salary      : " + salary);
    }
}