class BaseEmployee {
    String name;
    BaseEmployee(String name) { this.name = name; }
}

class Manager extends BaseEmployee {
    Manager(String name) { super(name); }
    void role() { System.out.println(name + " is a Project Manager."); }
}

class Developer extends BaseEmployee {
    Developer(String name) { super(name); }
    void role() { System.out.println(name + " is a Java Developer."); }
}

public class StaffHierarchy {
    public static void main(String[] args) {
        Manager m = new Manager("Jessi");
        Developer d = new Developer("Sany");
        m.role();
        d.role();
    }
}
