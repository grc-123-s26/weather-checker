import java.util.Scanner;

public class WeatherSummary {
    /**
     * Reads newline-delimited temperatures from System.in and prints summary
     * statistics to System.out.
     *
     * Example input:
     * 66.4
     * 77.1
     * 72.6
     *
     * Example output:
     * Max: 77.1
     * Min: 66.4
     * Average: 72.03333333333333
     *
     * @param args command line arguments (ignored)
     */
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        if (!console.hasNextDouble()) {
            console.close();
            return;
        }

        double temp = console.nextDouble();

        double max = temp;
        double min = temp;
        double sum = temp;
        int count = 1;

        while (console.hasNextDouble()) {
            temp = console.nextDouble();

            if (temp > max) {
                max = temp;
            }

            if (temp < min) {
                min = temp;
            }

            sum += temp;
            count++;
        }

        double average = sum / count;

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Average: " + average);

        console.close();
    }
}