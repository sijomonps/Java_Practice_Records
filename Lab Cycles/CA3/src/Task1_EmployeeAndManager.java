// Date: 02-08-2026

class Employee {
    int employeeId;
    String employeeName;
    double salary;

    // Constructor
    Employee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    // Display employee details
    void displayEmployee() {
        System.out.println("Employee Details");
        System.out.println("----------------");
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Salary        : " + salary);
    }
}

class Manager extends Employee {
    String department;
    double bonus;

    // Constructor
    Manager(int employeeId, String employeeName, double salary, String department, double bonus) {
        super(employeeId, employeeName, salary);
        this.department = department;
        this.bonus = bonus;
    }

    // Display manager details
    void displayManager() {
        System.out.println("\nManager Details");
        System.out.println("----------------");
        System.out.println("Department    : " + department);
        System.out.println("Bonus         : " + bonus);
    }
}

public class Task1_EmployeeAndManager {
    public static void main(String[] args) {
        // Create manager object
        Manager m = new Manager(101, "Arun", 50000, "Sales", 15000);

        // Display details
        m.displayEmployee();
        m.displayManager();
    }
}