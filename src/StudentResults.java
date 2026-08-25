import java.util.Scanner;
import java.util.InputMismatchException;

public class StudentResults {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] names = new String[5];
        double[] studentMarks = new double[5];
        char[] grades = new char[5];

        for (int i = 0; i < 5; i++) { //Loop 5 times
            System.out.println("Student " + (i + 1) + " of 5.");

            String firstName = askFirstName(scanner);
            String surName = askSurName(scanner);
            String fullName = getFullName(firstName, surName);
            double studentMark = askStudentMark(scanner);
            char grade = getGrade(studentMark);
            printStudentSummary(fullName, studentMark, grade); //Individual summary

            names[i] = fullName; //THIS IS HOW TO ADD SCANNER INPUT TO REGULAR ARRAYS
            studentMarks[i] = studentMark;
            grades[i] = grade;
        }

        //Total summary for all students at the end
        System.out.println("=== Student Summary ===");
        for (int i = 0; i < 5; i++) { //Loop 5 times for all students
            printStudentSummary(names[i], studentMarks[i], grades[i]);
        }
    }

    /**
     * * Helper methods defined below
     */

    private static String capitalise(String input) {
        if (input == null || input.isEmpty()) return input;
        return input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
    }

    private static String getFullName(String firstName, String surName) {
        String fullName = capitalise(firstName) + " " + capitalise(surName);
        return fullName;
    }

    private static String askFirstName(Scanner scanner) {
        String firstName; //Declare outside loop so variable is accessible

        while (true) { //Retry loop
            System.out.println("What is your first name");
            firstName = scanner.nextLine().trim();

            if (firstName.isEmpty()) { //Guard to prevent empty user input
                System.out.println("Name can't be blank - Please enter your name.");
                continue; //Let user retry loop if input empty
            }
            if (!firstName.matches("[a-zA-Z ]+")) {
                System.out.println("Please use letters and spaces only.");
                continue;
            }
            return firstName; //Upon valid input exit the method and pass the name back to main
        }
    }

    private static String askSurName(Scanner scanner) {
        String surName; //Declare outside loop so variable is accessible

        while (true) { //Retry loop
            System.out.println("And what is your surname?");
            surName = scanner.nextLine().trim();

            if (surName.isEmpty()) { //Guard to prevent empty user input
                System.out.println("Surname can't be blank - Please enter your name.");
                continue; //Let user retry loop if input empty
            }
            if (!surName.matches("[a-zA-Z ]+")) {
                System.out.println("Please use letters and spaces only.");
                continue;
            }
            return surName; //Upon valid input exit the method and pass the name back to main
        }
    }

    private static double askStudentMark(Scanner scanner) {
        double studentMark;

        while (true) {
            try {
                System.out.println("What mark did you receive?");
                studentMark = scanner.nextDouble();

                if (studentMark < 0 || studentMark > 100) {
                    System.out.println("Please enter a valid score between 0 and 100");
                    continue;
                }
                return studentMark;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a  number between 0 and 100");
                scanner.next();
            }
        }
    }

    private static char getGrade(double studentMark) {
        char grade;

        if (studentMark >= 50 && studentMark < 60) {
            grade = 'C';
            return grade;
        } else if (studentMark >= 60 && studentMark < 70) {
            grade = 'B';
            return grade;
        } else if (studentMark >= 70) {
            grade = 'A';
            return grade;
        } else {
            return 'F';
        }
    }

    private static void printStudentSummary(String fullName, double studentMark, char grade) {

        if (grade == 'A') {
            System.out.println(fullName + " scored " + studentMark + " and received a grade of " + grade + ", congratulations on top marks!");
        }
        if (grade == 'B') {
            System.out.println(fullName + " scored " + studentMark + " and received a grade of " + grade + ", congratulations on good marks!");
        }
        if (grade == 'C') {
            System.out.println(fullName + " scored " + studentMark + " and received a grade of " + grade + ", congratulations on passing!");
        }
        if (grade == 'F') {
            System.out.println(fullName + " scored " + studentMark + " and received a grade of " + grade + ", unfortunately you failed!");
        }
    }
}
