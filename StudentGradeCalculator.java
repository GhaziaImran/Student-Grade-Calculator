
import java.util.Scanner;

public class StudentGradeCalculator {

    // Method to calculate grade
    public static String calculateGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    //Method to calculate GPA
    public static double calculateGPA(double percentage) {

        if (percentage >= 90) {
            return 4.00;
        } else if (percentage >= 80) {
            return 3.70;
        } else if (percentage >= 70) {
            return 3.00;
        } else if (percentage >= 60) {
            return 2.00;
        } else if (percentage >= 50) {
            return 1.00;
        } else {
            return 0.00;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("-------------------------------------");
        System.out.println("      STUDENT GRADE CALCULATOR");
        System.out.println("-------------------------------------");

        System.out.print("Enter the number of subjects: ");
        int numberOfSubjects = scanner.nextInt();

        int totalMarks = 0;

        // Taking marks of all subjects
        for (int subject = 1; subject <= numberOfSubjects; subject++) {

            int marks;

            while (true) {

                System.out.print("Enter marks for Subject " + subject + " (0 - 100): ");
                marks = scanner.nextInt();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid input! Please enter marks between 0 and 100.");
                }
            }

            totalMarks += marks;
        }

        // Calculating average percentage
        double percentage = (double) totalMarks / numberOfSubjects;

        // Calculating grade
        String grade = calculateGrade(percentage);

        //Calculating GPA
        double gpa = calculateGPA(percentage);

        // Displaying Result
        System.out.println("\n--------------------------------------");
        System.out.println("             RESULT SUMMARY");
        System.out.println("----------------------------------------");
        System.out.println("Total Marks        : " + totalMarks);
        System.out.printf("Average Percentage : %.2f%%\n", percentage);
        System.out.println("Final Grade        : " + grade);
        System.out.printf("GPA                : %.2f / 4.00\n", gpa);
        System.out.println("-----------------------------------------");

        scanner.close();
    }
}
