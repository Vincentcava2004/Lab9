import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * Reads weekly sales data from a file and calculates totals.
 *
 * @author Vincent Cavaliere
 */
public class SalesAnalysis {

    /** Number of weeks in the month. */
    public static final int WEEKS_IN_MONTH = 4;

    /** Stores total sales for each week. */
    private double[] weeklyTotal;

    /** Tracks which line (week) is being processed. */
    private int lineNumber;

    /** Name of the input file. */
    private String inputFile;

    /**
     * Constructor.
     *
     * @param inputFile Name of the sales data file.
     */
    public SalesAnalysis(String inputFile) {
        this.inputFile = inputFile;
        weeklyTotal = new double[WEEKS_IN_MONTH];
        lineNumber = 0;
    }

    /**
     * Reads the file and processes each line.
     *
     * @throws IOException if file cannot be read
     */
    public void processFile() throws IOException {
        File file = new File(inputFile);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] salesArray = line.split(",");
            setArrayElement(salesArray);
        }

        scanner.close();
    }

    /**
     * Converts the String array to doubles and stores the weekly total.
     *
     * @param inArray Array of daily sales values
     */
    private void setArrayElement(String[] inArray) {
        double total = 0;

        for (String value : inArray) {
            total += Double.parseDouble(value);
        }

        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    /**
     * Displays weekly and monthly sales statistics.
     */
    public void writeOutput() {
        double totalSales = 0;
        double min = weeklyTotal[0];
        double max = weeklyTotal[0];
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyTotal.length; i++) {
            totalSales += weeklyTotal[i];

            if (weeklyTotal[i] < min) {
                min = weeklyTotal[i];
                minWeek = i;
            }

            if (weeklyTotal[i] > max) {
                max = weeklyTotal[i];
                maxWeek = i;
            }

            System.out.println("Week" + (i + 1) + " Info");
            System.out.printf("Total Sales: $%,.2f%n", weeklyTotal[i]);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n%n",
                    weeklyTotal[i] / 7);
        }

        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n",
                totalSales / WEEKS_IN_MONTH);
        System.out.println("Week" + (maxWeek + 1)
                + " had the highest amount of sales");
        System.out.println("Week" + (minWeek + 1)
                + " had the lowest amount of sales");
    }
}
