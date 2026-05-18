import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. View Students");
            System.out.println("4. Calculate Average");
            System.out.println("5. Maximum Marks");
            System.out.println("6. Minimum Marks");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();

                    manager.addStudent(name, marks);
                    break;

                case 2:
                    System.out.print("Enter student name to delete: ");
                    String deleteName = sc.nextLine();

                    manager.deleteStudent(deleteName);
                    break;

                case 3:
                    manager.viewStudents();
                    break;

                case 4:
                    manager.calculateAverage();
                    break;

                case 5:
                    manager.maxMarks();
                    break;

                case 6:
                    manager.minMarks();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}