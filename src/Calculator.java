import java.util.Scanner;
import java.util.InputMismatchException;

public class Calculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean validChoice = false;
        while (!validChoice) {
            /**
             * WHI IT WORKS WITH FALSE - BECAUSE IT LOOPS WHEN ITS FALSE AND TO SWITCH IT FOR BEING TRUE, VALID CHOICE WOULD HAVE TO BE FALSE FOR ALL CORRECT CHOICES SO VARIABLE NAME COULD BE INVALID CHOICE AND
             * Why this works with the boolean being false is because the ! means keep looping when the choice is not valid, i.e., false, and when the user enters a valid option, the condition to break out
             * of the loop is met, validChoice is now true, which breaks the loop.
             * It would also work with calling the variable invalidChoice and setting that to true with while (invalidChoice), the condition to break out would be a valid choice which you would
             * set invalidChoice = to false under the methods, which would NOT meet the condition for the loop to continue since invalidChoice would now be false and exit upon correct input
             */

            String userChoice = askUserChoice(scanner);

            switch (userChoice) {
                //Return methods would be better here but this is just an example of how to use void methods and print the result within the method, so I have an example
                case "addition" -> {
                    additionMethod(scanner);
                    validChoice = true;
                }
                case "subtraction" -> {
                    subtractionMethod(scanner);
                    validChoice = true;
                }
                case "multiplication" -> {
                    multiplicationMethod(scanner);
                    validChoice = true;
                }
                case "division" -> {
                    divisionMethod(scanner);
                    validChoice = true;
                }
                default -> {
                    System.out.println("Please enter a valid option");
                    System.out.println("=============================");
                    //validChoice = false is not required here as the loop will restart anyway since the value has not changed
                    //Do not need to call the method userChoice here as the loop will repeat anyway
                }
            }
        }
    }

    /**
     * Helper methods defined below
     */

    private static String askUserChoice(Scanner scanner) {
        String userChoice;

        while (true) {
            System.out.println("Please choose what you would like to do today, addition, subtraction, multiplication or division?");
            userChoice = scanner.nextLine().trim();

            if (userChoice.isEmpty()) {
                System.out.println("Please enter one of the above options");
                continue;
            }

            return userChoice;
        }
    }

    private static void additionMethod(Scanner scanner) {
        double x;
        double y;

        while (true) {

            try {
                System.out.println("Please enter your first number");
                x = scanner.nextDouble();
                break; // Break is here to break out of the loop upon successful input

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        while (true) {

            try {
                System.out.println("Please enter your second number");
                y = scanner.nextDouble();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        double answer = x + y;
        System.out.println("The answer is " + answer);
    }

    private static void subtractionMethod(Scanner scanner) {
        double x;
        double y;

        while (true) {

            try {
                System.out.println("Please enter your first number");
                x = scanner.nextDouble();
                break; // Break is here to break out of the loop upon successful input

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        while (true) {

            try {
                System.out.println("Please enter your second number");
                y = scanner.nextDouble();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        double answer = x - y;
        System.out.println("The answer is " + answer);
    }

    private static void multiplicationMethod(Scanner scanner) {
        double x;
        double y;

        while (true) {

            try {
                System.out.println("Please enter your first number");
                x = scanner.nextDouble();
                break; // Break is here to break out of the loop upon successful input

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        while (true) {

            try {
                System.out.println("Please enter your second number");
                y = scanner.nextDouble();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        double answer = x * y;
        System.out.println("The answer is " + answer);
    }

    private static void divisionMethod(Scanner scanner) {
        double x;
        double y;

        while (true) {

            try {
                System.out.println("Please enter your first number");
                x = scanner.nextDouble();
                break; // Break is here to break out of the loop upon successful input

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        while (true) {

            try {
                System.out.println("Please enter your second number");
                y = scanner.nextDouble();
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }

        double answer = x / y;
        System.out.println("The answer is " + answer);
    }
}

