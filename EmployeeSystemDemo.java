class Employee {
    double calculateSalary() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary = 30000;

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked = 40;
    double ratePerHour = 200;

    @Override
    double calculateSalary() {
        return hoursWorked * ratePerHour;
    }
}

public class EmployeeSystemDemo {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee();
        Employee e2 = new PartTimeEmployee();
        System.out.println("Full-Time Salary: " + e1.calculateSalary());
        System.out.println("Part-Time Salary: " + e2.calculateSalary());
    }
}