/**
 * This is a  class that encrypts and decrypts a phrase using three
 * different approaches.
 * 
 * The first approach is called the Vigenere Cipher.
 * The second approach is Playfair Cipher. 
 * The third approach is Caesar Cipher.
 * 
 * @author Leonid Dasilva
 * @version 10/12/2026
 */

public class CryptoManager {

	private static final char LOWER_RANGE = ' ';
	private static final char UPPER_RANGE = '_';
	// Use 64-character matrix (8X8) for Playfair cipher
	private static final String alphebet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 !\"#$%&'()*+,-./:;<=>?@[\\]^_";



	public static boolean isStringInBounds(String plainText) {

		for (int i = 0; i < plainText.length(); i++) {
			if (!((plainText.charAt(i) >= LOWER_RANGE) && (plainText.charAt(i) <= UPPER_RANGE))) {
				return false;

			}
		}
		return true;

	}





	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text based on the
	 * letters of a keyword. It works as below: Choose a keyword (e.g., KEY). Repeat
	 * the keyword to match the length of the plaintext. Each letter in the
	 * plaintext is shifted by the position of the corresponding letter in the
	 * keyword (A = 0, B = 1, ..., Z = 25).
	 */
	public static String vigenereEncryption(String plainText, String key) {
		String encryptedWord = "";

		for (int i = 0; i < plainText.length(); i++) {
			int plainIndex = plainText.charAt(i) - LOWER_RANGE;
			int keyIndex = key.charAt(i % key.length()) - LOWER_RANGE;

			int encryptedIndex = (plainIndex + keyIndex) % 64;
			encryptedWord += (char) (encryptedIndex + LOWER_RANGE);

		}

		return encryptedWord;
	}

	// Vigenere Decryption
	public static String vigenereDecryption(String encryptedText, String key) {
		String decryptedWord = "";

		for (int i = 0; i < encryptedText.length(); i++) {
			int encryptedIndex = encryptedText.charAt(i) - LOWER_RANGE;
			int keyIndex = key.charAt(i % key.length()) - LOWER_RANGE;

			int decryptedIndex = Math.floorMod(encryptedIndex - keyIndex, 64);
			decryptedWord += (char) (decryptedIndex + LOWER_RANGE);

		}

		return decryptedWord;
	}





	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one. It works
	 * as follows: A matrix (8X8 in our case) is built using a keyword Plaintext is
	 * split into letter pairs (e.g., ME ET YO UR). Encryption rules depend on the
	 * positions of the letters in the matrix: Same row: replace each letter with
	 * the one to its right. Same column: replace each with the one below.
	 * Rectangle: replace each letter with the one in its own row but in the column
	 * of the other letter in the pair.
	 */
	public static String playfairEncryption(String plainText, String key) {

		// Key String
		String disallowedChars = "";
		String startOfArray = "";
		String encryptedWord = "";

		String inArraylphebet = "";
		int indexInAlpha = 0;

		for (int i = 0; i < key.length(); i++) {

			if (disallowedChars.indexOf(key.charAt(i)) == -1) {
				startOfArray += key.charAt(i);
				disallowedChars += key.charAt(i);

			}
		}


		String[][] keyArray = new String[8][8];
		inArraylphebet = startOfArray;

		for (int i = 0; i < 64; i++) {

			if (startOfArray.indexOf(alphebet.charAt(i)) == -1) {
				inArraylphebet += alphebet.charAt(i);

			}
		}

		for (int i = 0; i < 8; i++) {

			for (int j = 0; j < 8; j++) {
				keyArray[i][j] = Character.toString(inArraylphebet.charAt((indexInAlpha)));
				indexInAlpha++;

			}
		}

		if ((plainText.length() % 2) == 1) {
			plainText += "X";

		}

		for (int i = 1; i < plainText.length(); i += 2) {

			int rowOfFirstChar = inArraylphebet.indexOf(plainText.charAt(i - 1)) / 8;
			int columnOfFirstChar = inArraylphebet.indexOf(plainText.charAt(i - 1)) % 8;
			int rowOfSecondChar = inArraylphebet.indexOf(plainText.charAt(i)) / 8;
			int columnOfSecondChar = inArraylphebet.indexOf(plainText.charAt(i)) % 8;

			if (rowOfFirstChar == rowOfSecondChar) {
				encryptedWord += keyArray[rowOfFirstChar][(columnOfFirstChar + 1) % 8];
				encryptedWord += keyArray[rowOfFirstChar][(columnOfSecondChar + 1) % 8];

			} 
			else if (columnOfFirstChar == columnOfSecondChar) {
				encryptedWord += keyArray[(rowOfFirstChar + 1) % 8][columnOfFirstChar];
				encryptedWord += keyArray[(rowOfSecondChar + 1) % 8][columnOfSecondChar];

			} 
			else {
				encryptedWord += keyArray[rowOfFirstChar][columnOfSecondChar];
				encryptedWord += keyArray[rowOfSecondChar][columnOfFirstChar];

			}
		}

		return encryptedWord;
	}

	// Vigenere Decryption
	public static String playfairDecryption(String encryptedText, String key) {
		// Key String
		String disallowedChars = "";
		String startOfArray = "";
		String decryptedWord = "";

		String inArraylphebet = "";
		int indexInAlpha = 0;

		for (int i = 0; i < key.length(); i++) {

			if (disallowedChars.indexOf(key.charAt(i)) == -1) {
				startOfArray += key.charAt(i);
				disallowedChars += key.charAt(i);

			}
		}

		String[][] keyArray = new String[8][8];

		inArraylphebet = startOfArray;

		for (int i = 0; i < 64; i++) {

			if (startOfArray.indexOf(alphebet.charAt(i)) == -1) {
				inArraylphebet += alphebet.charAt(i);

			}
		}

		for (int i = 0; i < 8; i++) {

			for (int j = 0; j < 8; j++) {
				keyArray[i][j] = Character.toString(inArraylphebet.charAt((indexInAlpha)));
				indexInAlpha++;

			}
		}

		for (int i = 1; i < encryptedText.length(); i += 2) {

			int rowOfFirstChar = inArraylphebet.indexOf(encryptedText.charAt(i - 1)) / 8;
			int columnOfFirstChar = inArraylphebet.indexOf(encryptedText.charAt(i - 1)) % 8;
			int rowOfSecondChar = inArraylphebet.indexOf(encryptedText.charAt(i)) / 8;
			int columnOfSecondChar = inArraylphebet.indexOf(encryptedText.charAt(i)) % 8;

			if (rowOfFirstChar == rowOfSecondChar) {
				decryptedWord += keyArray[rowOfFirstChar][((columnOfFirstChar + 7)) % 8];
				decryptedWord += keyArray[rowOfFirstChar][(columnOfSecondChar + 7) % 8];

			} 
			else if (columnOfFirstChar == columnOfSecondChar) {
				decryptedWord += keyArray[(rowOfFirstChar + 7) % 8][columnOfFirstChar];
				decryptedWord += keyArray[(rowOfSecondChar + 7) % 8][columnOfSecondChar];

			} 
			else {
				decryptedWord += keyArray[rowOfFirstChar][columnOfSecondChar];
				decryptedWord += keyArray[rowOfSecondChar][columnOfFirstChar];

			}
		}

		String newDecryptedWord = "";

		if (decryptedWord.endsWith("X")) {
			newDecryptedWord = decryptedWord.substring(0, decryptedWord.length() - 1);
		} 
		else {
			newDecryptedWord = decryptedWord;
		}

		return newDecryptedWord;
	}






	/**
	 * Caesar Cipher is a simple substitution cipher that replaces each letter in a
	 * message with a letter some fixed number of positions down the alphabet. For
	 * example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and
	 * so on.
	 */
	public static String caesarEncryption(String plainText, int key) {

		String encryptedWord = "";

		for (int i = 0; i < plainText.length(); i++)
		{
			int plainIndex = plainText.charAt(i) - 32;
			int encryptedIndex = ((plainIndex + key) % 64) + 32;

			encryptedWord += Character.toString((char)(encryptedIndex));
		}
		return encryptedWord;
	}


	//ceasar decryption
	public static String caesarDecryption(String encryptedText, int key) {

		String decryptedWord = "";

		for (int i = 0; i < encryptedText.length(); i++)
		{
			int plainIndex = encryptedText.charAt(i) - 32;
			int encryptedIndex = Math.floorMod(plainIndex - key, 64) + 32;

			decryptedWord += Character.toString((char)(encryptedIndex));
		}
		return decryptedWord;
	}

}

