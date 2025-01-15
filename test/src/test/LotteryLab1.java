package test;

import java.util.Scanner;

public class LotteryLab1 {
	private static int playerYes = 0;

	private static boolean arrayContains(int[] array, int number, int count) {
		for (int i = 0; i < count; i++) {
			if (array[i] == number) {
				return true;
			}
		}
		return false;
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		final int resultNumbers = 29;
		double totalWinAmount = 0;
		double totalSpent = 0;
		
		

		while (true) {
			System.out.println("-----------------------------");
			System.out.println("Player " + (playerYes + 1) + ":");
			System.out.print("How many numbers do you bet: ");
			int betCount = scanner.nextInt();

			int[] playerBets = new int[betCount];
			double[] prices = new double[betCount];
			double playerSpent = 0;
			double playerWinAmount = 0;

			for (int i = 0; i < betCount; i++) {
				int playerBet;

				while (true) {
					System.out.print("Num " + (i + 1) + ": ");
					playerBet = scanner.nextInt();

					if (!arrayContains(playerBets, playerBet, i)) {
						playerBets[i] = playerBet;
						break;
					}
					System.out.println("You already bet this number. Try again!");
				}

				System.out.print("Price " + (i + 1) + ": ");
				double price = scanner.nextDouble();				
				prices[i] = price;
				playerSpent += price;
				

//				if (playerBet == resultNumbers) {
//					playerWinAmount += price * 70;
//				}
				totalSpent += playerSpent;
				totalWinAmount += playerWinAmount;				
				

			}	
			int k = 0; 
			while(k<=0) {					
				System.out.print("One more player (y/n): ");
				char option = scanner.next().charAt(0);
				if (option == 'n' || option == 'N') {
					
					break;
				} else if (option == 'y' || option == 'Y') {
					playerYes++;					
					break;

				}else {
					System.out.println("Your Option has only y or n");
				}
				
				
			
			}		
							
			

			

//			System.out.println("-----------------------------");
//			System.out.print("Result: " + resultNumbers);
//			System.out.println();
//			if (playerWinAmount > 0) {
//				System.out.println("You win");
//				System.out.println("Amount = " + playerWinAmount + "$");
//			} else {
//				System.out.println("You lost");
//			}

			
		}
		
		
		
		
				
		
		
		

//		System.out.println("-----------------------------");
//		System.out.println("Money");
//		System.out.println("+ = " + totalSpent + "$");
//		System.out.println("- = " + totalWinAmount + "$");
//
//		scanner.close();
	}

}
