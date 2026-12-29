import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("\nRoll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("=======================================");
    }
}

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {

        System.out.print("\nEnter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100){
            System.out.println("Invalid marks!");
            return;
        }

        students.add(new Student(roll, name, marks));

        System.out.println("Student Added Successfully!");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }
    static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No Records Found!");
            return;
        }
        double total = 0;
        for (Student s : students) {
            total += s.marks;
        }

        double average = total / students.size();

        System.out.println("\nAverage Marks: " + average);
    }

    static void highestMarks() {

        if (students.isEmpty()) {
            System.out.println("No Records Found!");
            return;
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.marks > highest.marks) {
                highest = s;
            }
        }

        System.out.println("Highest Scoring Student:");
        highest.display();
    }
    static void lowestMarks() {
        if (students.isEmpty()) {
            System.out.println("No Records Found!");
            return;
        }
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.marks < lowest.marks) {
                lowest = s;
            }
        }
        System.out.println("Lowest Scoring Student:");
        lowest.display();
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===============STUDENT GRADE TRACKER ===============\n");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Highest Marks");
            System.out.println("5. Lowest Marks");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            switch(choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    calculateAverage();
                    break;
                case 4:
                    highestMarks();
                    break;
                case 5:
                    lowestMarks();
                    break;
                case 6:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
        sc.close();
    }
}
