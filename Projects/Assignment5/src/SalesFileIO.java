import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Provides methods for reading sales data from a file and writing a summary of
 * the sales data to an output file.
 *
 * @author Leonid Dasilva
 */

public class SalesFileIO {

	/**
	 * Reads sales data from a specified file.
	 *
	 * @param fileName the name of the input file
	 * @return a two-dimensional array containing sales data
	 * @throws IOException if the file cannot be read
	 */
	public static double[][] readSalesData(String fileName) throws IOException {

		File newFile = new File(fileName);
		Scanner sc = new Scanner(newFile);

		ArrayList<String> listOfInts = new ArrayList<>();

		while (sc.hasNextLine()) {
			String lineOfInt = sc.nextLine().trim();

			if (!lineOfInt.isEmpty()) {
				listOfInts.add(lineOfInt);
			}
		}

		sc.close();

		double[][] data = new double[listOfInts.size()][];

		for (int i = 0; i < listOfInts.size(); i++) {

			String[] listSplit = listOfInts.get(i).split("\\s+");

			data[i] = new double[listSplit.length];

			for (int innerI = 0; innerI < listSplit.length; innerI++) {
				data[i][innerI] = Double.parseDouble(listSplit[innerI]);
			}
		}

		return data;
	}

	/**
	 * Writes a summary of the sales data to an output file.
	 *
	 * @param fileName the name of the output file
	 * @param data     the two-dimensional sales array
	 * @throws FileNotFoundException if the output file cannot be created
	 */
	public static void writeSummary(String fileName, double[][] data) throws FileNotFoundException {

		PrintWriter outputFile = new PrintWriter(fileName);

		outputFile.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));

		outputFile.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));

		outputFile.printf("Highest sale: %.2f%n", SalesDataUtility.getHighestInArray(data));

		outputFile.printf("Lowest sale: %.2f%n", SalesDataUtility.getLowestInArray(data));

		outputFile.println();

		// Row totals
		for (int i = 0; i < data.length; i++) {
			outputFile.printf("Row %d total: %.2f%n", i, SalesDataUtility.getRowTotal(data, i));
		}

		outputFile.println();

		// Column totals
		int maxColumns = 0;

		for (int i = 0; i < data.length; i++) {
			if (data[i].length > maxColumns) {
				maxColumns = data[i].length;
			}
		}

		for (int i = 0; i < maxColumns; i++) {
			outputFile.printf("Column %d total: %.2f%n", i, SalesDataUtility.getColumnTotal(data, i));
		}

		outputFile.close();
	}
}