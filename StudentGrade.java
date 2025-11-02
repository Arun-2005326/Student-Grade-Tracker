import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;


    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGrade{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter " + name + "'s grade: ");
            double grade = sc.nextDouble();
            sc.nextLine(); 
            students.add(new Student(name, grade));
        }


        System.out.println("\n===== STUDENT GRADE REPORT =====");
        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String topStudent = "";
        String lowStudent = "";

        for (Student s : students) {
            System.out.println("Name: " + s.name + " | Grade: " + s.grade);
            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
                topStudent = s.name;
            }

            if (s.grade < lowest) {
                lowest = s.grade;
                lowStudent = s.name;
            }
        }

        double average = total / students.size();

        System.out.println("\n===== SUMMARY =====");
        System.out.printf("Average Grade: %.2f\n", average);
        System.out.println("Highest Grade: " + highest + " (by " + topStudent + ")");
        System.out.println("Lowest Grade: " + lowest + " (by " + lowStudent + ")");

        sc.close();
    }
}
