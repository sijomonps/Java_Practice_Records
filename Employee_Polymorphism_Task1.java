class Employee{
    void calculateSalary(){
        System.out.println("Employee Class");
    }
}
class Manager extends Employee{
    void calculateSalary(){
        System.out.println("Manager Salary");
    }
}
class Developer extends Employee{
    void calculateSalary(){
        System.out.println("Developer Salary");
    }
}
class Intern extends Employee{
    void calculateSalary(){
        System.out.println("Intern Salary");
    }
}

public class Employee_Polymorphism_Task1 {
    public static void main(String[] args){
     Employee emp;
     emp = new Manager();
     emp.calculateSalary();
    }
}
