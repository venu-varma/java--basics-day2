class Student {
    String name;
    int age;
    double marks;

    Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
}

public class StudentInfoSystem {

    public static void main(String[] args) {

        Student[] students = new Student[3];

        students[0] = new Student("Venu", 20, 88.5);
        students[1] = new Student("Varma", 21, 91.0);
        students[2] = new Student("Rohan", 19, 84.5);

        double totalMarks = 0;

        System.out.println("Name   Age   Marks");

        for (Student s : students) {
            System.out.println(s.name + "   " + s.age + "   " + s.marks);
            totalMarks += s.marks;
        }

        double average = totalMarks / students.length;
        System.out.println("Average Marks: " + average);
    }
}


