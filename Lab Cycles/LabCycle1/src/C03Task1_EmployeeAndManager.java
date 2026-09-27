// Date: 07-07-2026

package Other.LabCycle1.src;

class Employee{

    int employeeId;
    String employeeName;
    int salary;

    // Constructor
    Employee(){
        employeeId = 101;
        employeeName = "Arun";
        salary = 50000;
    }
    void displayEmployee() {
        System.out.println("Employee Details");
        System.out.println("----------------");
        System.out.println("Employee Id: "+ employeeId);
        System.out.println("Employee Name: "+ employeeName);
        System.out.println("Employee Salary: "+ salary);
    }
}

class Manager extends Employee{
    String department;
    int bonus;

    // Constructor
    Manager() {
        department = "Sales";
        bonus = 15000;
    }

    void displayManager(){
        System.out.println("Manager  Details");
        System.out.println("----------------");
        System.out.println("Employee Salary: "+ department);
        System.out.println("Employee Salary: "+ bonus);
    }
}

public class C03Task1_EmployeeAndManager {
    public static void main(String[] args){
        // Create manager object
        Manager m = new Manager();

        // Display details
        m.displayEmployee();
        m.displayManager();
    }
}
