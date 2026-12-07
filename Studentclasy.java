import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int rollNumber;
        int[] marks = new int[5];

        int total = 0;
        double percentage;
        String grade;
        boolean passed = true;

        String[] subjects = {
            "Subject 1",
            "Subject 2",
            "Subject 3",
            "Subject 4",
            "Subject 5"
        };

        System.out.println("================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter roll number: ");
        rollNumber = sc.nextInt();

        for (int i = 0; i < 5; i++) {

            System.out.print("Enter marks in "
                    + subjects[i] + ": ");

            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                sc.close();
                return;
            }

            total += marks[i];

            if (marks[i] < 35) {
                passed = false;
            }
        }

        percentage = total / 5.0;

        if (!passed) {
            grade = "F";
        } else if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n================================");
        System.out.println("          STUDENT MARKSHEET");
        System.out.println("================================");

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);

        for (int i = 0; i < 5; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }

        System.out.println("--------------------------------");
        System.out.println("Total Marks: " + total + "/500");
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        if (passed) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("================================");

        sc.close();
    }
}
