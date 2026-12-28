public class BookUtility {

	private static double rate = 1;

	public static double convertDollarToEuro(double amount){
		return amount * 0.97 * rate;
	}

}