import java.util.Scanner;

public class MovieDriverTask2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Movie newMovie = new Movie();
		String response;

		do {
			System.out.println("Enter the name of a movie: ");

			newMovie.setTitle(sc.nextLine());

			System.out.println("Enter the rating of the movie: ");
			newMovie.setRating(sc.next());

			System.out.println("Enter the number of tickets sold for this movie: ");
			newMovie.setSoldTickets(sc.nextInt());
			sc.nextLine();

			System.out.println("Do you want to enter another movie (y or n)");
			response = sc.next();
			sc.nextLine();
		}while(response.equalsIgnoreCase("Y"));

		System.out.println("Goodbye");
		sc.close();
	}
}
