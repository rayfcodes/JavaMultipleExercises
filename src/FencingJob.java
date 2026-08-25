import java.util.Scanner;
import java.util.InputMismatchException;

public class FencingJob {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double gardenLength = askLengthOfGarden(scanner);
        double totalLengthOfGarden = calculateTotalGardenLength(gardenLength, scanner);
        double materialPrice = getMaterialChoice(scanner);
        double priceOfJob = calculatePriceOfJob(totalLengthOfGarden, materialPrice);
        printPricingOverview (priceOfJob, totalLengthOfGarden);
    }

    /**
     * * Helper methods defined below
     */

    private static double askLengthOfGarden(Scanner scanner) {
        double gardenLength;

        while (true) {
            try {
                System.out.println("What is the length of one side of your garden in metres?");
                gardenLength = scanner.nextDouble();

                if (gardenLength < 0 || gardenLength == 0) {
                    System.out.println("Your garden cannot have no length of be less than 0m, please enter a valid length");
                    continue;
                }
                return gardenLength;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number.");
                scanner.next();
            }
        }
    }

    private static double calculateTotalGardenLength(double gardenLength, Scanner scanner) {
        return gardenLength * 4;
    }

    private static double getMaterialChoice(Scanner scanner) {
        int materialChoice;

        while (true) {
            try {
                System.out.println("What material would you like? Please select: " +
                        "\n1 Wood " +
                        "\n2 PVC " +
                        "\n3 Metal Composite");
                materialChoice = scanner.nextInt();

                switch (materialChoice) {
                    case 1 -> {
                        return 25;
                    }
                    case 2 -> {
                        return 42.5;
                    }
                    case 3 -> {
                        return 130;
                    }
                    default -> System.out.println("Please choose 1, 2 or 3");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter either 1, 2 or 3");
                scanner.next();
            }
        }
    }

    private static double calculatePriceOfJob (Double totalLengthOfGarden, double materialPrice) {
        return totalLengthOfGarden * materialPrice;
    }

    private static void printPricingOverview (double priceOfJob, double totalLengthOfGarden) {
        System.out.println("--- Pricing Overview ---");
        System.out.printf("At a length of %.2f with your chosen material, your total cost is: %.2f", totalLengthOfGarden, priceOfJob);

    }
}
