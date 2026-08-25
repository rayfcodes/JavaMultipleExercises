import java.util.InputMismatchException;
import java.util.Scanner;

public class TravellingExpenses {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String fullName = askFullName(scanner);// NEW helper set to save line space
        fullName = capitalise(fullName);       // Ask for fullName only
        double engineCapacity = getEngineCapacity(scanner);
        double distanceTravelled = getDistanceTravelled (scanner);
        double travelExpenses = calculateTravelExpenses (engineCapacity, distanceTravelled);
        printTravelExpensesSummary (fullName, travelExpenses);
    }

    /**
     * * Helper methods defined below
     */

    //NEW capitalise to suit asking name in one line
    private static String capitalise(String input) {
        if (input == null || input.isEmpty()) return input;
        String[] parts = input.toLowerCase().split("\\s+");
        String result = "";

        for (String part : parts) {
            result += part.substring(0, 1).toUpperCase()
                    + part.substring(1) + " ";
        }

        return result.trim();
    }

    //NEW Helper set for just asking one name
    private static String askFullName(Scanner scanner) {
        String fullName; //Declare outside loop so variable is accessible

        while (true) { //Retry loop
            System.out.println("What is your first name");
            fullName = scanner.nextLine().trim();

            if (fullName.isEmpty()) { //Guard to prevent empty user input
                System.out.println("Name can't be blank - Please enter your name.");
                continue; //Let user retry loop if input empty
            }
            if (!fullName.matches("[a-zA-Z ]+")) {
                System.out.println("Please use letters and spaces only.");
                continue;
            }
            return fullName; //Upon valid input exit the method and pass the name back to main
        }
    }

    private static double getEngineCapacity (Scanner scanner) {
        int engineCapacity;

        while (true) {
            try {
                System.out.println("What was you engine capacity? Please select: " +
                        "\n1 for up to 1100cc " +
                        "\n2 for 1101 to 1500cc " +
                        "\n3 for more than 1500cc");
                engineCapacity = scanner.nextInt();

                switch (engineCapacity) {
                    case 1 -> {
                        System.out.println("Your allowance is 6p per mile");
                        return 0.06;
                    }
                    case 2 -> {
                        System.out.println("Your allowance is 7p per mile");
                        return 0.07;
                    }
                    case 3 -> {
                        System.out.println("Your allowance is 8p per mile");
                        return 0.08;
                    }
                    default -> System.out.println("Please choose 1, 2 or 3");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter either 1, 2 or 3");
                scanner.next();
            }
        }
    }

    private static double getDistanceTravelled (Scanner scanner) {
        double distanceTravelled;

        while (true) {
            try {
                System.out.println("How many miles did you travel?");
                distanceTravelled = scanner.nextDouble();
                return distanceTravelled;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a mileage in numbers");
                scanner.next();
            }
        }
    }

    private static double calculateTravelExpenses (double engineCapacity, double distanceTravelled) {
        double travelExpenses = engineCapacity * distanceTravelled;
        return travelExpenses;
    }

    private static void printTravelExpensesSummary (String fullName, double travelExpenses) {
        System.out.printf(fullName + " you owe £%.2f", travelExpenses);
    }
}


