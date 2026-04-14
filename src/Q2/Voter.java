package Q2;

// Voter class
class Voter {

    int voterId;
    String name;
    int age;

    // Parameterized constructor
    Voter(int voterId, String name, int age) throws Exception {

        // Check if age is valid
        if (age < 18) {
            throw new Exception("invalid age for voter");
        }

        // Assign values
        this.voterId = voterId;
        this.name = name;
        this.age = age;
    }

    // Display voter details
    void display() {
        System.out.println("\n--- Voter Details ---");
        System.out.println("Voter ID: " + voterId);
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
    }
}
