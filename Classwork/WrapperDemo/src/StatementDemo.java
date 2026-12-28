
public class StatementDemo {

	public void main(String[] args) {

		String statement = "The Cable News Network is a multinational cable news channel headquartered\n"
				+ " in Atlanta, Georgia, U.S. It is owned by CNN Global, which is part of Warner Bros. Discovery.";

		System.out.println("Starts with A: " + statement.startsWith("A"));

		System.out.println("Ends with a period: " + statement.endsWith("."));


		System.out.print("Indices of periods: ");
		for (int i = 0; i < statement.length(); i++) {

			if (statement.charAt(i) == '.') {
				System.out.print(i + " ");
			}
		}


		System.out.println();
		System.out.println();


		String finalString = statement.replace(',', ';');

		System.out.println("Updated statement: " + finalString);


	}
}
