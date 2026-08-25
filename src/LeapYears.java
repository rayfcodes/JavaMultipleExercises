import java.util.Scanner;
import java.util.InputMismatchException;

public class LeapYears {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean runAgain = true;
        while (runAgain) {

            int userYear = getUserInput(scanner);
            boolean leapYear = checkIfLeapYear(userYear);
            printConfirmLeapYear(leapYear, userYear);

           runAgain = askToRunAgain(scanner);

        }

    }

    /**
     * Helper methods defined below
     */

    private static int getUserInput(Scanner scanner) {
        int year;

        while (true) {
            try {
                System.out.println("What year do you want to check?");
                year = scanner.nextInt();

                if (year <= 0 ) {
                    System.out.println("Please enter a year after 0");
                    scanner.next();
                }
                return year;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid year");
            }
        }
    }

    private static boolean checkIfLeapYear (int userYear) {

        if (userYear%4 == 0 && userYear%100 != 0) {
            return true;
        } else if (userYear%4 == 0 && userYear%100 == 0 && userYear%400 == 0) {
            return true;
        } else {
            return false;
        }
    }

    private static void printConfirmLeapYear (boolean leapYear, int userYear) {
        if (leapYear) {
            System.out.println("The year " + userYear + " is a leap year");
        } else {
            System.out.println("The year " + userYear + " is not a leap year");
        }
    }

    private static boolean askToRunAgain (Scanner scanner) {
        int userChoice;

        while (true) {
            try {
                System.out.println("Please choose \n1 to run again or \n2 to close the program");
                userChoice = scanner.nextInt();

                if (userChoice == 1) {
                    System.out.println("=========================");
                    return true;

                } else if (userChoice == 2) {
                    return false;

                } else {
                    System.out.println("Please choose either 1 or 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter 1 or 2");
                scanner.next();
            }
        }
    }
}
