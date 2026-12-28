
public class WrapperDemo {

	public static void main(String[] args) {

		int num = 10;
		Integer wrappedNum = num;

		Integer wrappedValue = 20;
		int value = wrappedValue;

		String ageAsString = "25";
		int age = Integer.parseInt(ageAsString);
		age += 10;

		System.out.println("My age is: " + age);

		String salaryAsString = "2500.55";
		double salary = Double.parseDouble(salaryAsString);
		salary *= 1.25;

		System.out.println("My salary is: " + salary);
	}
}
