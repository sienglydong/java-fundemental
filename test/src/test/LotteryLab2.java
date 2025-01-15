package test;

import java.util.Scanner;

public class LotteryLab2 {

	private static Scanner scanner = new Scanner(System.in);
	private static int totalDays = 0;
	private static double multiplier = 80;
	private static double[][] moneyByDays = new double[100][2];

	private static void display() {
		System.out.println("1. Play");
		System.out.println("2. Check Report");
		System.out.println("3. Exit");
		int choice;
		do {
			System.out.print("Please choose: ");
			choice = scanner.nextInt();

			if (!(choice > 0 && choice < 4)) {
				System.out.print("(invalid!) ");
			}
		} while (!(choice > 0 && choice < 4));
		scanner.nextLine();
		
		
		boolean running = true;

		do {
			
			System.out.println("----------------------------------");

			switch (choice) {
			case 1:
				playMenu();
				break;
			case 2:
				checkoutMenu();
				break;
			case 3:
				running = false;
				break;
			}
		} while (running);
	}	
	
	private static boolean isContainsDuplicate(int[] numBetList, int numBet, int count) {
		for (int i = 0; i < count; i++) {
			if (numBetList[i] == numBet) {
				return true;
			}
		}
		return false;
	}

	private static void playMenu() {
		System.out.println("--------------------------");
		totalDays++;
		double[][] winnersList = new double[100][100];
		int totalWinners = 0;
		int totalPlayers = 1;
		boolean startProgram = true;
		System.out.println("Day " + totalDays + ":");
		do {
			System.out.println("\tPlayer " + totalPlayers);
			String playOption;			
			int lotteryResult = 29;
			int totalBet;
			

			do {
				System.out.print("How many numbers you bet: ");
				totalBet = scanner.nextInt();				
				if (totalBet <= 0) {
					System.out.print("(again) ");
				}
			} while (totalBet <= 0);
			scanner.nextLine();		
			
			int[] bettingNumbersList = new int[totalBet];

			for (int i = 0; i < totalBet; i++) {
				int numBet;
				while (true) {
					System.out.print("Num " + (i + 1) + ": ");
					numBet = scanner.nextInt();

					if (!isContainsDuplicate(bettingNumbersList, numBet, i)) {
						bettingNumbersList[i] = numBet;
						break;
					}
					System.out.println("You already bet this number. Try again!");
				}
				double price;
				do {
					System.out.print("price " + (i + 1) + ": ");
					price = scanner.nextDouble();
					if (price <= 0) {
						System.out.print("(again) ");
					}
				} while (price <= 0);

				moneyByDays[totalDays - 1][0] += price;

				if (numBet == lotteryResult) {
					winnersList[totalWinners] = new double[] { totalPlayers, price };
					totalWinners++;
					moneyByDays[totalDays - 1][1] += (price * multiplier);
				}
			}
		

			do {
				System.out.print("One more player(y/n): ");
				playOption = scanner.next();
				if (!(playOption.equals("n") || playOption.equals("y"))) {
					System.out.print("(again) ");
				}
			} while (!(playOption.equals("n") || playOption.equals("y")));
			scanner.nextLine();

			if (playOption.equals("n")) {
				startProgram = false;
			}
			totalPlayers++;
		} while (startProgram);

		System.out.println("--------------------------");

		if (totalWinners == 0) {
			System.out.println("No winner");
		} else {
			System.out.println("Winner List");
			System.out.println("Player" + "\t" + "Amount");
			for (int i = 0; i < totalWinners; i++) {
				int playerNumber = (int) winnersList[i][0];
				double winningPrice = winnersList[i][1] * multiplier;
				System.out.println(playerNumber + "\t" + winningPrice);
			}
		}

		System.out.println("--------------------------");
	}

	private static void checkoutMenu() {
		System.out.println("-----------------------");
		System.out.println("Day\tMoney +\tMoney -");

		for (int i = 0; i < totalDays; i++) {
			System.out.println((i + 1) + "\t" + moneyByDays[i][0] + "\t" + moneyByDays[i][1]);
		}
	}

	public static void main(String[] args) {
		display();
	}

}
