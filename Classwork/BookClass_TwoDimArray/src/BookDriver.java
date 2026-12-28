import java.util.Scanner;

public class BookDriver {	
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double[][] prices = new double[3][3];

		// input for possible prices
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 3; col++) {

				System.out.print("Enter book " + (row + 1) + " possible price " + (col + 1) + ": ");

				prices[row][col] = sc.nextDouble();
			}
			System.out.println();
		}


		// Output for row totals
		for (int row = 0; row < 3; row++) {

			double total = 0;

			for (int col = 0; col < 3; col++) {
				total += prices[row][col];
			}

			System.out.printf("Total Row for book %d: $%.2f%n", row + 1, total);
		}

		System.out.println();

		double total = 0;

		// Output for column total
		for (int col = 0; col < 3; col++) {

			double columnTotal = 0;

			for (int row = 0; row < 3; row++) {

				columnTotal += prices[row][col];
			}

			System.out.printf("Total Column %d: $%.2f%n", col + 1, columnTotal);

			total += columnTotal;
		}


		System.out.printf("%ntotal: $%.2f%n", total);

		sc.close();
	}

}
