class BaseEmployee {
    String name;
    BaseEmployee(String name) {
        this.name = name;
    }
    void work() {
        System.out.println(name + " is working.");
    }
}

class Manager extends BaseEmployee {
    Manager(String name) {
        super(name);
    }
    void manage() {
        System.out.println(name + " is managing the team.");
    }
}

class Developer extends BaseEmployee {
    Developer(String name) {
        super(name);
    }
    void develop() {
        System.out.println(name + " is writing Java code.");
    }
}

public class EmployeeHierarchyDemo {
    public static void main(String[] args) {
        Manager m = new Manager("Rahim");
        m.work();
        m.manage();

        Developer d = new Developer("Karim");
        d.work();
        d.develop();
    }
}