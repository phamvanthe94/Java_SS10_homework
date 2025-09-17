package SS10_ex04;

public class Student {
    // Field
    String name;
    // Constructor

    public Student() {
    }

    public Student(String name) {
        this.name = name;
    }
    // Method


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Sinh viên : " + name;
    }
}
