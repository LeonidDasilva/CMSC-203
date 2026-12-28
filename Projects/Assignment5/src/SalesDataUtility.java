/**
 * Provides utility methods for calculating sales data stored in a
 * two-dimensional array.
 *
 * @author Leonid Dasilva
 */

public class SalesDataUtility {

	/**
	 * Calculates the total of all values in the array.
	 *
	 * @param data the two-dimensional array of sales data
	 * @return the total of all values in the array
	 */
	public static double getTotal(double[][] data) {

		double total = 0;

		for (int i = 0; i < data.length; i++) {

			for (int innerI = 0; innerI < data[i].length; innerI++) {

				total += data[i][innerI];

			}

		}

		return total;

	}

	/**
	 * Calculates the average of all values in the array.
	 *
	 * @param data the two-dimensional array of sales data
	 * @return the average of all values in the array
	 */
	public static double getAverage(double[][] data) {

		double average = 0;

		int length = 0;

		for (int i = 0; i < data.length; i++) {

			for (int innerI = 0; innerI < data[i].length; innerI++) {

				average += data[i][innerI];

			}

			length += data[i].length;

		}

		return average / length;

	}

	/**
	 * Calculates the total of the values in a specified row.
	 *
	 * @param data the two-dimensional array of sales data
	 * @param row  the row to calculate the total for
	 * @return the total of the specified row, or -1 if the row does not exist
	 */
	public static double getRowTotal(double[][] data, int row) {

		double total = 0;

		if ((row >= 0) && (row < data.length)){

			for (int i = 0; i < data[row].length; i++) {

				total += data[row][i];

			}

			return  total;

		}
		return -1;

	}

	/**
	 * Calculates the total of the values in a specified column.
	 *
	 * @param data the two-dimensional array of sales data
	 * @param col  the column to calculate the total for
	 * @return the total of the specified column
	 */
	public static double getColumnTotal(double[][] data, int col) {

		double total = 0;

		for (int i = 0; i < data.length; i++) {

			if ((col >= 0) && (col < data[i].length)) {

				total += data[i][col];

			}

		}

		return total;

	}

	/**
	 * Finds the highest value in a specified row.
	 *
	 * @param data the two-dimensional array of sales data
	 * @param row  the row to search for the highest value
	 * @return the highest value in the specified row, or -1 if the row does not
	 *         exist
	 */
	public static double getHighestInRow(double[][] data, int row) {

		if ((row < 0) || (row >= data.length) || (data[row].length == 0)) {
			return -1;
		}

		double highest = data[row][0];

		for (int i = 1; i < data[row].length; i++) {

			if (highest < data[row][i]) {
				highest = data[row][i];
			}

		}

		return highest;
	}

	/**
	 * Finds the lowest value in a specified row.
	 *
	 * @param data the two-dimensional array of sales data
	 * @param row  the row to search for the lowest value
	 * @return the lowest value in the specified row, or -1 if the row does not
	 *         exist
	 */
	public static double getLowestInRow(double[][] data, int row) {

		if ((row < 0) || (row >= data.length) || (data[row].length == 0)) {
			return -1;
		}

		double lowest = data[row][0];

		for (int i = 1; i < data[row].length; i++) {

			if (lowest > data[row][i]) {
				lowest = data[row][i];
			}

		}

		return lowest;
	}

	/**
	 * Finds the highest value in the entire array.
	 *
	 * @param data the two-dimensional array of sales data
	 * @return the highest value in the array
	 */
	public static double getHighestInArray(double[][] data) {

		if (data.length == 0) {
			return -1;
		}

		double highest = -1;
		boolean found = false;

		for (int i = 0; i < data.length; i++) {

			for (int j = 0; j < data[i].length; j++) {

				if (!found || (data[i][j] > highest)) {
					highest = data[i][j];
					found = true;
				}

			}

		}

		return found ? highest : -1;
	}

	/**
	 * Finds the lowest value in the entire array.
	 *
	 * @param data the two-dimensional array of sales data
	 * @return the lowest value in the array
	 */
	public static double getLowestInArray(double[][] data) {

		if (data.length == 0) {
			return -1;
		}

		double lowest = -1;
		boolean found = false;

		for (int i = 0; i < data.length; i++) {

			for (int j = 0; j < data[i].length; j++) {

				if (!found || (data[i][j] < lowest)) {
					lowest = data[i][j];
					found = true;
				}

			}

		}

		return found ? lowest : -1;
	}
}
