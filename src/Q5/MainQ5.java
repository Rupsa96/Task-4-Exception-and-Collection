package Q5;
/*
Q5. Use Collection Classes to store Integers.
Create methods for:
a) pushing elements onto the stack
b) popping elements from the stack
c) checking if the stack is empty
*/

import java.util.Scanner;

public class MainQ5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StackOperations s = new StackOperations();

        while (true) {
            // Menu
            System.out.println("\n1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Check if Empty");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // Push
                    System.out.print("Enter value: ");
                    int value = sc.nextInt();
                    s.pushElement(value);
                    break;

                case 2:
                    // Pop
                    s.popElement();
                    break;

                case 3:
                    // Check empty
                    s.checkEmpty();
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
