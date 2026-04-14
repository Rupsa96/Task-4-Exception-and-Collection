package Q4;

import java.util.HashMap;

class StudentGrades {

    // Creating HashMap
    HashMap<String, Integer> map = new HashMap<>();

    // Method to add student
    void addStudent(String name, int grade) {
        map.put(name, grade);
        System.out.println("Student added successfully.");
    }

    // Method to remove student
    void removeStudent(String name) {
        if (map.containsKey(name)) {
            map.remove(name);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Method to display grade
    void displayGrade(String name) {
        if (map.containsKey(name)) {
            System.out.println("Grade of " + name + ": " + map.get(name));
        } else {
            System.out.println("Student not found.");
        }
    }
}
