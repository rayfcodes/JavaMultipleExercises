/**
 * Add rounding to 2d.p and pound signs
 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class Banking {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double currentBalance = getCurrentBalance(scanner);

        boolean reRunConfirmed = true; //Place flag below currentBalance to ensure the user does not need to keep inputting their balance and the program works it out itself
        while (reRunConfirmed) {

            int userChoice = askUserChoice(scanner);

            if (userChoice == 1) {
                currentBalance = makeDeposit(currentBalance, scanner); //Reusing the original currentBalance variable so it is updated accordingly, DO NOT need to make a new variable name for each method if you just want to update/change one
            }

            if (userChoice == 2) {
                currentBalance = makeWithdrawal(currentBalance, scanner);
            }

            if (userChoice == 3) {
               checkBalance(currentBalance); //Changed to a void method since no changes are being made to the variable and nothing needs to be returned
            }

            reRunConfirmed = askToRunAgain(scanner); //If they do not want to rerun the program, it returns false and exits the rerun loop

        }
        System.out.println("Your balance after the transaction today is " + currentBalance); //Print here outside the rerun loop so this doesn't print every time the user wants to try again, and only prints this final message after they exit
    }

    /**
     * * Helper methods defined below
     */

    private static double getCurrentBalance(Scanner scanner) {
        double balance;

        while (true) {
            try {
                System.out.println("Please input your current balance");
                balance = scanner.nextDouble();
                return balance;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }
    }

    private static int askUserChoice(Scanner scanner) {
        int userOption;

        while (true) {
            try {
                System.out.println("Welcome to your account, what you like to do today?" +
                        "\n1 To make a deposit" +
                        "\n2 To make a withdrawal" +
                        "\n3 To view your account balance");
                userOption = scanner.nextInt();

                if (userOption < 1 || userOption > 3) {
                    System.out.println("Please enter a valid option");
                    continue;
                }
                return userOption;
            } catch (InputMismatchException e) {
                System.out.println("Please choose either 1, 2 or 3");
                scanner.next();
            }
        }
    }

    private static double makeDeposit(double currentBalance, Scanner scanner) {
        double depositAmount;
        double newBalance;

        while (true) {
            try {
                System.out.println("How much would you like to deposit?");
                depositAmount = scanner.nextDouble();

                newBalance = currentBalance + depositAmount; // This line must be HERE BEFORE THE BREAK to successfully add up to the balance after deposit so it doesn't break out of the loop and before the addition meaning the new balance would stay as current balance

                System.out.println("Your new balance after the deposit is " + newBalance); //Same as above, must be printed here unless you want to print at the end

                break; //break out of loop and return later - could just use return here instead
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }
        return newBalance;
    }

    private static double makeWithdrawal(double currentBalance, Scanner scanner) {
        double withdrawalAmount;
        double newBalance;

        while (true) {
            try {
                System.out.println("How much would you like to withdraw?");
                withdrawalAmount = scanner.nextDouble();

                if (withdrawalAmount > currentBalance) {
                    System.out.println("You cannot withdraw more than you have unless you have an overdraft set up with us");
                    continue;
                    /** set up an overdraft account feature here in combination with passwords and accounts so each user can have the option to set
                     ** an overdraft to a max limit, and it is tied to the account
                     **/
                }

                newBalance = currentBalance - withdrawalAmount; // This line must be HERE BEFORE THE BREAK to successfully add up to the balance after deposit so it doesn't break out of the loop and before the addition meaning the new balance would stay as current balance

                System.out.println("Your new balance after the withdrawal is " + newBalance); //Same as above, must be printed here unless you want to print at the end

                return newBalance; //Return used here to show both work compared to previous method
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }
    }

    private static void checkBalance(double currentBalance) {
        System.out.println("Your current balance is " + currentBalance);
        //DO NOT need a RETURN here since we are not returning a value and a void method will exit automatically when its finished executing
    }

    private static boolean askToRunAgain(Scanner scanner) {
        System.out.println("Please select: \n1 To choose again \n2 To exit the program");
        int reRunChoice;

        while (true) {
            try {
                reRunChoice = scanner.nextInt();
                scanner.nextLine();

                if (reRunChoice == 1) {
                    System.out.println("No problem, please choose an option");
                    System.out.println("=====================================");
                    return true;
                } else if (reRunChoice == 2) {
                    System.out.println("Closing program");
                    return false;
                } else {
                    System.out.println("Please enter either 1 or 2");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please choose 1 or 2");
                scanner.next();
            }
        }
    }
}

