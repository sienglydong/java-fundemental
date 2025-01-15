package code.java.basic.bank;

import java.util.List;
import java.util.Map;

public class BankAccountController {
	public List<BankAccount> create(List<BankAccount> accounts) {
		int n = Utils.getInt("Enter n: ");
		
		for (int i = 0; i < n; i++) {
			String accountName = Utils.getString("Enter account name: ");
			String accountNum = Utils.getString("Enter account number: ");
			double balance = Utils.getDouble("Enter balance: ");
			
			accounts.add( new BankAccount(accountNum, accountName, balance));
		}
		
		return accounts;
	}
	
	
	public void show(List<BankAccount> accounts) {
		for (BankAccount acc : accounts) {
			System.out.println(acc.getAccountName() + " " + acc.getAccountNumber() + " " + acc.getBalance());
		}
	}
	
	public List<BankAccount> transfer(List<BankAccount> accounts, String acc1, String acc2, double balance) {
		for (BankAccount acc : accounts) {
			if (acc.getAccountNumber() == acc1) {
				acc.setBalance(acc.getBalance() - balance);
				accounts.add(acc);
				
			}
			if (acc.getAccountNumber() == acc2) {
				acc.setBalance(acc.getBalance() + balance);
				accounts.add(acc);
			}
		}
		return accounts;
	}
}
