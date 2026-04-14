package Q2;
/*
Q2. Create a class Voter(voterId, name, age) with parameterized constructor.

Requirement:
1. If age is less than 18, throw an exception.
2. The exception message should be: "invalid age for voter".
*/
import java.util.Scanner;
// Main class
public class MainQ2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Taking user input
            System.out.print("Enter Voter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            // Creating object
            Voter v1 = new Voter(id, name, age);
            v1.display();

        } catch (Exception e) {
            // Handle exception
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
