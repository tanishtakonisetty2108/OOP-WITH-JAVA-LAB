class Student {
    int id;
    int marks;

    Student(int id, int marks) {
        this.id = id;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Marks: " + marks);
    }
}

public class MemoryDemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, 90);
        Student s2 = new Student(102, 85);
        Student s3 = new Student(103, 95);

        s1.display();
        s2.display();
        s3.display();

        s1.marks = 98;

        System.out.println("Updated marks: " + s1.marks);
    }
}