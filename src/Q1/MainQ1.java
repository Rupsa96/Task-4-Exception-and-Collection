package Q1;
/*
Q1. Ramesh is developing a student management system for a university.
In this system, you have a Student class to represent student information.

Requirements:
1. Create a class Student with attributes:
   - rollNo
   - name
   - age
   - course

2. Initialize values using a parameterized constructor.

3. If the age of the student is not between 15 and 21,
   throw a user-defined exception "AgeNotWithinRangeException".

4. If the name contains numbers or special symbols,
   throw a user-defined exception "NameNotValidException".

5. Define both exception classes.
*/
public class MainQ1 {

    public static void main(String[] args) {

        try {
            // Creating valid student
            //Student s1 = new Student(1, "Rupsa", 20, "B.Tech");


            // Uncomment to test invalid cases:

            // Invalid age
            // Student s1 = new Student(2, "Riya", 25, "B.Tech");

            // Invalid name
            Student s1 = new Student(3, "Riya123", 19, "B.Tech");


            s1.display();

        } catch (AgeNotWithinRangeException | NameNotValidException e) {

            // Catch and display exception message
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
