import java.util.Scanner;

public class StudentResultCalculator{

    // Constants
    private static final int MAX_MARKS = 100;
    private static final int PASS_MARKS = 33;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Basic student details
        System.out.println("===== STUDENT RESULT CALCULATOR =====\n");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        String rollNo = sc.nextLine();

        // 2. Subject details
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        String[] subjects = new String[n];
        int[] marks = new int[n];

        System.out.println("\nEnter subject names:");
        for (int i = 0; i < n; i++) {
            System.out.print("Subject " + (i + 1) + " name: ");
            subjects[i] = sc.nextLine();
        }

        // 3. Input marks with validation
        System.out.println("\nEnter marks (0 to " + MAX_MARKS + "):");
        for (int i = 0; i < n; i++) {
            marks[i] = readValidMarks(sc, subjects[i]);
        }

        // 4. Calculations
        int total = calculateTotal(marks);
        double percentage = (double) total / n;

        String grade = getGrade(percentage);
        String division = getDivision(percentage);

        boolean allPass = checkAllPass(marks);

        // 5. Output Marksheet
        System.out.println("\n\n========== MARKSHEET ==========");
        System.out.println("Name       : " + name);
        System.out.println("Roll No.   : " + rollNo);
        System.out.println("-------------------------------");
        System.out.printf("%-20s %5s %5s%n", "Subject", "Marks", "Status");
        System.out.println("-------------------------------");

        for (int i = 0; i < n; i++) {
            String status = (marks[i] >= PASS_MARKS) ? "PASS" : "FAIL";
            System.out.printf("%-20s %5d %5s%n", subjects[i], marks[i], status);
        }

        System.out.println("-------------------------------");
        System.out.println("Total Marks : " + total + " / " + (n * MAX_MARKS));
        System.out.printf("Percentage  : %.2f%%\n", percentage);
        System.out.println("Grade       : " + grade);
        System.out.println("Division    : " + division);
        System.out.println("Overall     : " + (allPass ? "PASS ✅" : "FAIL ❌"));
        System.out.println("================================");

        sc.close();
    }

    // Read marks for one subject with validation
    private static int readValidMarks(Scanner sc, String subjectName) {
        int m;
        while (true) {
            System.out.print("Marks in " + subjectName + ": ");
            m = sc.nextInt();
            if (m >= 0 && m <= MAX_MARKS) {
                return m;
            } else {
                System.out.println("Invalid input! Marks must be between 0 and " + MAX_MARKS + ". Try again.");
            }
        }
    }

    // Calculate total of all marks
    private static int calculateTotal(int[] marks) {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum;
    }

    // Find grade based on percentage
    private static String getGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }

    // Division (classification) based on percentage
    private static String getDivision(double percentage) {
        if (percentage >= 75) return "Distinction";
        else if (percentage >= 60) return "First Division";
        else if (percentage >= 45) return "Second Division";
        else if (percentage >= 33) return "Third Division";
        else return "Fail";
    }

    // Check if student passed all subjects
    private static boolean checkAllPass(int[] marks) {
        for (int m : marks) {
            if (m < PASS_MARKS) {
                return false;
            }
        }
        return true;
    }
}
