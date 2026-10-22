/**
 * The ProperytDriver class implements the Property & ManagementCompany classes.
 * 
 * @author Leonid Dasilva
 * 
 * @version 10/15/26
 */


import java.util.Scanner;


public class PropertyDriver {

	public static void main(String[] args) {

		// Objects
		Scanner sc = new Scanner(System.in);
		ManagementCompany newCompany = new ManagementCompany("Campus Realty", "123-45-6789");


		int input;


		do {
			System.out.println("====================================");
			System.out.println("Assignment 4: Property Manager");
			System.out.println("====================================");
			System.out.println("1 - Add Property");
			System.out.println("2 - Display All Properties");
			System.out.println("3 - Show Total Rent");
			System.out.println("4 - Exit");
			System.out.print("Enter choice (1-4): ");
			input = sc.nextInt();
			sc.nextLine();

			switch (input) {
			case 1:                                                                                                                   // Case 1
				if (newCompany.isFull()) {
					System.out.println("Error: Cannot add, properties array is full.");
					break;
				}

				System.out.print("Enter property name: ");
				String propertyName = sc.nextLine();

				System.out.print("Enter city: ");
				String city = sc.nextLine();

				System.out.print("Enter monthly rent: ");
				double rent = sc.nextDouble();
				sc.nextLine();

				System.out.print("Enter owner name: ");
				String owner = sc.nextLine();

				Property property = new Property(propertyName, city, rent, owner);

				int index = newCompany.addProperty(property);

				if (index != -1) {
					System.out.println("Property added at index " + index + ".");
				}
				break;

			case 2:                                                                                                                   // Case 2
				System.out.println("Management Company: " + newCompany.getName() + " (Tax ID: " + newCompany.getTaxId() + ")");

				System.out.println("Properties:");

				for (int i = 0; i < newCompany.getPropertyCount(); i++) {

					Property p = newCompany.getProperty(i);

					System.out.printf("%d: %s, %s, Rent: $%.2f, Owner: %s%n", i, p.getPropertyName(), p.getCity(), p.getRentAmount(),
							p.getOwner());
				}

				System.out.printf("Total Rent: $%.2f%n", newCompany.totalRent());
				break;

			case 3:                                                                                                                   // Case 3
				System.out.printf("Total rent: $%.2f%n", newCompany.totalRent());
				break;

			case 4:                                                                                                                   // Case 4
				System.out.println("Exiting Program...");
				break;

			default:                                                                                                                   // Default
				System.out.println("Error: Selected option does not exist.");

			}

			System.out.println();

		} while (input != 4);

		sc.close();
	}
}

