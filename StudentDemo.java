class Student {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Jessi Bawm", 264626);
        s1.display();
    }
}
