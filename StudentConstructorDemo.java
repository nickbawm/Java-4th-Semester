class Student {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Student Name: " + name + ", ID: " + id);
    }
}

public class StudentConstructorDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Tanvir", 101);
        s1.display();
    }
}