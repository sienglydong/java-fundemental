package code.java.basic.bank;

public class Bank  {
	protected String bankName;
	protected BankAccount[] bankAccounts;	
	
	public Bank() {
		
	}
		
public Bank(String bankName,BankAccount[] bankAccounts) {
		super();
		this.bankName = bankName;
		this.bankAccounts = bankAccounts;
	}


	public void displayAccounts() {
		for(BankAccount bankAccount : bankAccounts){		
			System.out.println(bankAccount);
		}
		
	}			

	
	private boolean isEnoughbalance(BankAccount bankAccount , double amount) {
		/*if(bankAccount.getBalance() >= amount) {
			return true;
			
		}
		return false;
		*/
		return bankAccount.getBalance()>=amount;
		
	}
	private boolean isValidAmount(double amount) {
		return amount > 0;
		
	}
	private void withdraw(BankAccount bankAccont, double amount) {
		double balance = bankAccont.getBalance() - amount;
		bankAccont.setBalance(balance);
		
	}
	
	private void deposit(BankAccount bankAccont, double amount) {
		double balance = bankAccont.getBalance() + amount;
		bankAccont.setBalance(balance);
		
	}
	
	private BankAccount getAccountNumber(String accountNumber) {

		for(BankAccount bankAccount : bankAccounts) {
			if(bankAccount.getAccountNumber().equals(accountNumber)) {
				
				return bankAccount;			
			}
			
		}
		return null;
		
	}
	
	public void transfer(String accountSource, String accountTarget , double amount) {
		BankAccount source = getAccountNumber(accountSource);
		if(source == null) {
			System.out.println("Invalid Source account number");
			return;
			
		}
		BankAccount target = getAccountNumber(accountTarget);
		if(target == null) {
			System.out.println("Invalid Target account number");
			return;
			
		}
		Boolean isEnoughBalance = isEnoughbalance(source, amount);
		if(!isEnoughBalance) {
			System.out.println("Your Balance is not Enough!");
			return;
			
		}
		if(!isValidAmount(amount)) {
			System.out.println("Amount must be greater than 0");
			return;
			
		}
		withdraw(source, amount);
		deposit(target, amount);
		
	}
	/*public BankAccount[] createAcc() {
		
	}*/
	

}
