package code.java.basic.bank;

import java.util.ArrayList;
import java.util.List;

public class BankApplication {

	public static void main(String[] args) {
//		int numberofopenacc=2;
//		BankAccount bankAccount = new BankAccount();
//		bankAccount.createAccounts(numberofopenacc);
//		Bank bank = new Bank();
//		bank.displayAccounts();
		List<BankAccount> accounts = new ArrayList<>();
		BankAccountController test = new BankAccountController();
		
		List<BankAccount> list = test.create(accounts);
		accounts.addAll(list);
		test.show(accounts);
		accounts = test.transfer(accounts, "1", "2", 100);
		test.show(accounts);
		

}
}