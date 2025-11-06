import java.util.Scanner;

public class StudentCGPA {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Student ID: ");
        String studentId = input.nextLine();

        System.out.print("Number of Courses: ");
        int n = input.nextInt();

        double totalGradePoints = 0;
        double totalCredits = 0;
        double earnedCredits = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("\nC" + i + ":");

            System.out.print("  Credit (Max 3): ");
            double credit = input.nextDouble();

            System.out.print("  CT (Max 30): ");
            double ct = input.nextDouble();

            System.out.print("  AT (Max 10): ");
            double at = input.nextDouble();

            System.out.print("  FE (Max 60): ");
            double fe = input.nextDouble();

            double totalMark = ct + at + fe;
            double gradePoint = 0.0;
            String grade = "";

            if (totalMark >= 80) {
                gradePoint = 4.00;
                grade = "A+";
            } else if (totalMark >= 75) {
                gradePoint = 3.75;
                grade = "A";
            } else if (totalMark >= 70) {
                gradePoint = 3.50;
                grade = "A-";
            } else if (totalMark >= 65) {
                gradePoint = 3.25;
                grade = "B+";
            } else if (totalMark >= 60) {
                gradePoint = 3.00;
                grade = "B";
            } else if (totalMark >= 55) {
                gradePoint = 2.75;
                grade = "B-";
            } else if (totalMark >= 50) {
                gradePoint = 2.50;
                grade = "C+";
            } else if (totalMark >= 45) {
                gradePoint = 2.25;
                grade = "C";
            } else if (totalMark >= 40) {
                gradePoint = 2.00;
                grade = "D";
            } else {
                gradePoint = 0.00;
                grade = "F";
            }

            totalGradePoints += gradePoint * credit;
            totalCredits += credit;
            if (gradePoint > 0.0) {
                earnedCredits += credit;
            }
        }

        double cgpa = totalGradePoints / totalCredits;

        System.out.println("\n-------------------------------");
        System.out.println("Student ID: " + studentId);
        System.out.println("Credit Taken: " + totalCredits);
        System.out.println("Credit Earned: " + earnedCredits);
        System.out.printf("CGPA: %.2f\n", cgpa);

        String finalGrade = "";
        if (cgpa >= 4.00) finalGrade = "A+";
        else if (cgpa >= 3.75) finalGrade = "A";
        else if (cgpa >= 3.50) finalGrade = "A-";
        else if (cgpa >= 3.25) finalGrade = "B+";
        else if (cgpa >= 3.00) finalGrade = "B";
        else if (cgpa >= 2.75) finalGrade = "B-";
        else if (cgpa >= 2.50) finalGrade = "C+";
        else if (cgpa >= 2.25) finalGrade = "C";
        else if (cgpa >= 2.00) finalGrade = "D";
        else finalGrade = "F";

        System.out.println("Grade: " + finalGrade);
    }
}