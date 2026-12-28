
public class RecursionDriver {

	public static void main(String[] args) {

		printReverse(10);

	}

	public static void printReverse(int n) {

		if (n == 0) {
			System.out.println(0);
		}

		else {
			System.out.println(n);
			printReverse(n - 1);
		}

	}
}
