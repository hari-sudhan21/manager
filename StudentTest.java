class Student {
    int rollNo;
    String name;

    Student() {
        rollNo = 101;
        name = "Haris";
    }

    void display() {
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Student s = new Student();

        s.display();
    }
}