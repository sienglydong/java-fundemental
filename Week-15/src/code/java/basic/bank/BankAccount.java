package code.java.basic.bank;

public class BankAccount {
	
	private String accountNumber;
	private String accountName;
	private double balance;
	
	public BankAccount() {
		
	}	
	

	public BankAccount(String accountNumber, String accountName, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountName = accountName;
		this.balance = balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "BankAccount [accountNumber=" + accountNumber + ", accountName=" + accountName + ", balance=" + balance
				+ "]";
	}
	
	public BankAccount createAccount() {
		String accountName = Utils.getString("Please Input AccountName:");
		String accountNumber = Utils.getString("Pleae Input AccountNumber");
		double balance =  Utils.getDouble("Please Input balance: ");
		BankAccount bankAccount = new BankAccount(accountNumber, accountName, balance);
		return bankAccount;
		
		
	}
	public BankAccount[] createAccounts(int n ) {
		BankAccount[] bankAccounts = new BankAccount[n];
		for(int i = 0; i<n; i++) {
			bankAccounts[i]= createAccount();
		}
		return bankAccounts;
		
	}
	
	

}
