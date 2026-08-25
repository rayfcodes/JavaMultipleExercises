import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.ArrayList;

public class Basketball {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList <String> playerNames = new ArrayList<>();
        ArrayList <Integer> playerNumbers = new ArrayList<>();
        ArrayList <Integer> totalPointsScored = new ArrayList<>();
        ArrayList <Integer> avgPointsScored = new ArrayList<>();

        boolean reRunConfirmed = true;
        while (reRunConfirmed) {

            String firstName = askFirstName(scanner);
            String surName = askSurName(scanner);
            String fullName = getFullName(firstName, surName);
            int squadNumber = askSquadNumber(scanner);
            int pointsScored = askPointsScored(scanner);
            int gamesPlayed = 3;
            int averagePoints = getAveragePoints(pointsScored, gamesPlayed);

            System.out.println(fullName + " ,number " + squadNumber + ", scored " + pointsScored + " in the first three games");
            System.out.println("Their average over the 3 games was " + averagePoints);

                playerNames.add(fullName);
                playerNumbers.add(squadNumber);
                totalPointsScored.add(pointsScored);
                avgPointsScored.add(averagePoints);

            reRunConfirmed = askToRunAgain (scanner);

            printPlayerOverview(playerNames, playerNumbers, totalPointsScored, avgPointsScored);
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
            System.out.println("Please enter the player's first name");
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

    private static int askSquadNumber(Scanner scanner) {
        int squadNumber;

        while (true) {
            try {
                System.out.println("What is your squad number?");
                squadNumber = scanner.nextInt();

                if (squadNumber < 0 || squadNumber > 99) {
                    System.out.println("Please enter a valid squad number between 0 and 99");
                    continue;
                }
                return squadNumber;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a whole number between 0 and 99");
                scanner.next();
            }
        }
    }

    private static int askPointsScored(Scanner scanner) {
        int pointsScored;

        while (true) {
            try {
                System.out.println("How many points did they score in the first 3 games?");
                pointsScored = scanner.nextInt();
                return pointsScored;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a whole number between 0 and 99");
                scanner.next();
            }
        }
    }

    private static int getAveragePoints(int pointsScored, int gamesPlayed) {
        if (pointsScored == 0) {
            return 0; //Avoid dividing by 0
        }
        double averagePoints = (double) pointsScored/gamesPlayed;
        return (int) Math.round(averagePoints);
    }

    private static boolean askToRunAgain(Scanner scanner) {
        System.out.println("Please select: \n1 To view another players stats \n2 To exit the program");
        int reRunChoice;

        while (true) {
            try {
                reRunChoice = scanner.nextInt();
                scanner.nextLine();

                if (reRunChoice == 1) {
                    System.out.println("No problem, please enter the next players stats");
                    System.out.println();
                    return true;
                } else if (reRunChoice == 2) {
                    System.out.println("Closing program and displaying stats");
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

    private static void printPlayerOverview (
    ArrayList <String> playerNames,
    ArrayList <Integer> playerNumbers,
    ArrayList <Integer> totalPointsScored,
    ArrayList <Integer> avgPointsScored) {
        System.out.println("---Player Stats Overview---");

        for (int i = 0; i < playerNames.size(); i++) {
            System.out.println(playerNames.get(i) + " (#" + playerNumbers.get(i) + ") scored " + totalPointsScored.get(i) +
                    " point and averaged " + avgPointsScored.get(i) + " over 3 games");
        }
    }
}

