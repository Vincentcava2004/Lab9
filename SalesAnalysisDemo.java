import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * Driver class for the SalesAnalysis program.
 *
 * @author Vincent Cavaliere
 */
public class SalesAnalysisDemo {

    /**
     * Main method.
     *
     * @param args Command line arguments
     * @throws IOException if file cannot be read
     */
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the SalesData.txt file: ");
        String fileName = keyboard.nextLine();

        File file = new File(fileName);

        while (!file.exists()) {
            System.out.print("File not found. Enter the path again: ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }

        SalesAnalysis salesAnalysis = new SalesAnalysis(fileName);

        salesAnalysis.processFile();
        salesAnalysis.writeOutput();

        keyboard.close();
    }
}
