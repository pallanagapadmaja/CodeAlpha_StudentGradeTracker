import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, int marks) {
        students.add(new Student(name, marks));
        System.out.println("Student Added Successfully!");
    }

    public void deleteStudent(String name) {
        boolean found = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).name.equalsIgnoreCase(name)) {
                students.remove(i);
                found = true;
                System.out.println("Student Deleted Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }

    public void viewStudents() {
        if (students.size() == 0) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n===== Student Report =====");

        for (Student s : students) {
            System.out.println(
                "Name: " + s.name +
                " | Marks: " + s.marks +
                " | Grade: " + s.getGrade()
            );
        }
    }

    public void calculateAverage() {
        if (students.size() == 0) {
            System.out.println("No student data available.");
            return;
        }

        int total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        double avg = (double) total / students.size();
        System.out.println("Average Marks: " + avg);
    }
    public void minMarks() {
    if (students.isEmpty()) {
        System.out.println("No student data available.");
        return;
    }

    Student minStudent = students.get(0);

    for (Student s : students) {
        if (s.marks < minStudent.marks) { 
            minStudent = s;
        }
    }

    System.out.println("Minimum Marks: " + minStudent.marks +
            " (Student: " + minStudent.name + ")");
}
    public void maxMarks() {
    if (students.isEmpty()) {
        System.out.println("No student data available.");
        return;
    }

    Student maxStudent = students.get(0);

    for (Student s : students) {
        if (s.marks > maxStudent.marks) {
            maxStudent = s;
        }
    }

    System.out.println("Maximum Marks: " + maxStudent.marks +
            " (Student: " + maxStudent.name + ")");
} 
}