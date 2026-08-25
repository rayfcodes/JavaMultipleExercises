import java.util.Scanner;
import java.util.InputMismatchException;

public class ComputerGamesShop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String firstName = askFirstName(scanner);
        String surName = askSurName(scanner);
        String fullName = getFullName(firstName, surName);
        System.out.println("Are you a student?" + fullName + "?");
        boolean student = getStudentStatus(scanner);
        printCustomerSummary(fullName, student);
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

    private static boolean getStudentStatus(Scanner scanner) {
        int studentStatus;

        while (true) {
            try {
                System.out.println("Please select: \n1 If you are \n2 If you are not");
                studentStatus = scanner.nextInt();

                if (studentStatus == 1) {
                    System.out.println("You get a discount!");
                    return true;
                } else if (studentStatus == 2) {
                    System.out.println("Sorry, but you wont receive our discount");
                    return false;
                } else {
                    System.out.println("Please choose either 1 or 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please choose option 1 or 2");
                scanner.next();
            }
        }
    }

    private static void printCustomerSummary (String fullName, boolean student) {
        System.out.println("\n--- Customer Summary ---");

        if (student) {
            System.out.println(fullName + ", since you are a student, you are eligible for a discount!");
        } if (!student) {
            System.out.println(fullName + ", you are not a student so you're not eligible for the discount");
        }
    }
}
