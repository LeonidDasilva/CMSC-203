import java.util.Scanner;

public class EvenAmounts {

	public static void main(String[] args) {
		
		double first;
		double second;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first amount: ");
		first = sc.nextDouble();
		
		System.out.println("Enter the second amount: ");
		second = sc.nextDouble();
		
		gatherNums(first, second);
		

	}
	
	public static void gatherNums(double first, double second) {
		
		double diff = first - second;
		
		System.out.printf("The difference between $%,f and $%,f is $%,f", first, second, diff);
		
	}

}
