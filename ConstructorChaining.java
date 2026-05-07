package module2;

/*
 * Constructor Chaining in Java:
 * Constructor chaining means calling one constructor
 * from another constructor within the same class.
 *
 * this() keyword is used for constructor chaining.
 */

public class ConstructorChaining {

    int studentId;
    String studentName;
    double studentMarks;

    // Default Constructor
    public ConstructorChaining() {

        // Calling parameterized constructor
        this(101);

        System.out.println("Default Constructor Called");
    }

    // Constructor with one parameter
   public  ConstructorChaining(int id) {

        // Calling another constructor
        this(id, "Abhishek");

        System.out.println("Constructor with One Parameter");
    }

    // Constructor with two parameters
   public  ConstructorChaining(int id, String name) {

        // Calling another constructor
        this(id, name, 85.5);

        System.out.println("Constructor with Two Parameters");
    }

    // Constructor with three parameters
   public  ConstructorChaining(int id, String name, double marks) {

        studentId = id;
        studentName = name;
        studentMarks = marks;

        System.out.println("Constructor with Three Parameters");
    }

    // Method to display details
    void displayDetails() {

        System.out.println("\nStudent Details");
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Marks: " + studentMarks);
    }

    public static void main(String[] args) {

        // Creating object
        ConstructorChaining obj = new ConstructorChaining();

        // Displaying details
        obj.displayDetails();
    }
}