
public class CheckingAccount extends BankAccount {

	private static final double FEE = 0.15;

	/**
	 * Constructor for CheckingAccount
	 * @param name owner's name
	 * @param amount initial balance
	 */
	public CheckingAccount(String name, double amount) {
		super(name, amount);
		setAccountNumber(getAccountNumber() + "-10");
	}


	@Override
	public boolean withdraw(double amount) {
		amount = amount + FEE;
		return super.withdraw(amount);
	}
}