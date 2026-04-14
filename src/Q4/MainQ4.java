package Q4;

/*
Q4. Create a HashMap where keys are student names (strings)
and values are their corresponding grades (integers).
Create methods to add a new student, remove a student,
and display a student's grade by name.
*/


import java.util.Scanner;


public class MainQ4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentGrades sg = new StudentGrades();

        while (true) {
            // Menu for user
            System.out.println("\n1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Grade");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // Add student
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter grade: ");
                    int grade = sc.nextInt();

                    sg.addStudent(name, grade);
                    break;

                case 2:
                    // Remove student
                    sc.nextLine();
                    System.out.print("Enter name to remove: ");
                    name = sc.nextLine();

                    sg.removeStudent(name);
                    break;

                case 3:
                    // Display grade
                    sc.nextLine();
                    System.out.print("Enter name to search: ");
                    name = sc.nextLine();

                    sg.displayGrade(name);
                    break;

                case 4:
                    // Exit
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
