abstract class Employee {
    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    double monthlySalary = 35000;
    double calculateSalary() { return monthlySalary; }
}

class PartTimeEmployee extends Employee {
    int hours = 40;
    double rate = 500;
    double calculateSalary() { return hours * rate; }
}

public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee();
        Employee e2 = new PartTimeEmployee();
        System.out.println("Full-Time Salary: " + e1.calculateSalary());
        System.out.println("Part-Time Salary: " + e2.calculateSalary());
    }
}
