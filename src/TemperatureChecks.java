import java.util.Scanner;
import java.util.InputMismatchException;

public class TemperatureChecks {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] temperatures = new double[5];

        for (int i = 0; i < 5; i++) {
            double temperature = getTemperatures(scanner);

            temperatures[i] = temperature;
        }

        double totalTemp = getTotalTemp (temperatures);
        double avgTemp = getAvgTemp (totalTemp, temperatures);
        printTempSummary (totalTemp,avgTemp);
    }

    /**
     * * Helper methods defined below
     */

    private static double getTemperatures(Scanner scanner) {
        double temp;
        while (true) {
            try {
                System.out.println("Please enter a temperature in °C");
                temp = scanner.nextDouble();

                if (temp < -100 || temp > 100) {
                    System.out.println("Please enter a valid temperature between -100 and 100°C");
                    continue;
                }
                return temp;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number");
                scanner.next();
            }
        }
    }

    private static double getTotalTemp (double[] temperatures) {
        double total = 0;

        for (int i = 0; i < 5; i++) {
            total += temperatures[i];
        }
        return total;
    }

    private static double getAvgTemp (double totalTemp, double[] temperatures) {
        double avg = totalTemp/temperatures.length;
        return avg;
    }

    private static void printTempSummary (double totalTemp, double avgTemp) {
        System.out.println("The total of the temperatures is " + totalTemp +
                "\n The average temperature is " + avgTemp);
    }
}
