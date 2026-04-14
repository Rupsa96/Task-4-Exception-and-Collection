package Q3;
/*
Q3. Store name of weekdays in an array (starting from "Sunday" at 0 index).
Ask day position from user and print day name.
Handle array index out of bound exception and give proper message if
user enters day index outside range (0-6).
*/

import java.util.Scanner;

public class Q3_Weekdays {
    public static void main(String[] args) {

        // Array storing weekdays
        String[] days = {
                "Sunday", "Monday", "Tuesday",
                "Wednesday", "Thursday", "Friday", "Saturday"
        };

        Scanner sc = new Scanner(System.in);

        try {
            // Taking user input
            System.out.print("Enter day index (0-6): ");
            int index = sc.nextInt();

            // Accessing array
            System.out.println("Day is: " + days[index]);

        } catch (ArrayIndexOutOfBoundsException e) {
            // Handling invalid index
            System.out.println("Error: Please enter index between 0 and 6 only.");
        }
    }
}