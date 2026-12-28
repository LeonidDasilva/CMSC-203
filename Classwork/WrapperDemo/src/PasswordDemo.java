
public class PasswordDemo {

	public static void main(String[] args) {

		String password = "Hell@ 3Friend!";
		System.out.println("**************Analyzing " + password);

		processPassword(password);
	}

	public static void processPassword(String password) {

		for (int i = 0; i < password.length(); i++) {

			char ch = password.charAt(i);

			if (Character.isDigit(ch)) {
				System.out.println(ch + " is digit");
			}
			if (Character.isLetter(ch)) {

				if (Character.isUpperCase(ch)) {
					System.out.println(ch + " is uppercase character");

				} else if (Character.isLowerCase(ch)) {
					System.out.println(ch + " is lowercase character");

				}
			}

			if (Character.isWhitespace(ch)) {
				System.out.println(ch + " is a whitespace");
			}
		}
	}
}
