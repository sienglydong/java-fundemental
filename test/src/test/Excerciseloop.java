package test;

import java.util.Scanner;
import java.util.TreeMap;

public class Excerciseloop {

	public static void main() {

		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Your UserName:");
		String userName = scanner.nextLine();
		userName.toLowerCase();
		System.out.println("Enter Your Password:");
		String password = scanner.nextLine();
		password.toLowerCase();

		int countPass = 0;
		int countFail = 0;
		int i = 0;
		if (userName.equals("siengly") && password.equals("su23")) {
			for (i = 0; i < 100; i++) {
				System.out.println("Student" + (i + 1) + ":");
				System.out.println("Enter Your Java Score:");
				double javaScore = scanner.nextDouble();
				double SaScore = 0;
				double AcdScore = 0;

				if (javaScore > 0 && javaScore <= 100) {
					System.out.println("Enter Your ACD Score:");
					AcdScore = scanner.nextDouble();
					if (AcdScore > 0 && AcdScore <= 100) {
						System.out.println("Enter Your SA Score:");
						SaScore = scanner.nextDouble();

						if (SaScore > 0 && SaScore <= 100) {
							double total = javaScore + AcdScore + SaScore;
							System.out.println("total Score:" + total);
							double average = total / 3;
							System.out.println("Average:" + average);
							if (average >= 50 && average <= 100) {
								countPass++;
							} else {
								countFail++;
							}

						} else {
							System.out.println("U should Enter the number between 0-100!");
							int y = 0;
							do {
								System.out.println("Enter Your SA Score again:");
								double SaScore1 = scanner.nextDouble();
								if (SaScore1 > 0 && SaScore1 <= 100) {
									SaScore = SaScore1;
									double total = javaScore + AcdScore + SaScore;
									System.out.println("total Score:" + total);
									double average = total / 3;
									System.out.println("Average:" + average);
									if (average >= 50 && average <= 100) {
										countPass++;
									} else {
										countFail++;
									}
									break;
								}

							} while (y < 100);

						}

					} else {

						System.out.println("U should Enter the number between 0-100!");
						int k = 0;
						while (k < 100) {
							System.out.println("Enter Your ACD Score again:");
							double AcdScore1 = scanner.nextDouble();
							if (AcdScore1 > 0 && AcdScore1 <= 100) {
								AcdScore = AcdScore1;
								System.out.println("Enter Your SA Score:");
								SaScore = scanner.nextDouble();
								double total = javaScore + AcdScore + SaScore;
								System.out.println("total Score:" + total);
								double average = total / 3;
								System.out.println("Average:" + average);
								if (average >= 50 && average <= 100) {
									countPass++;
								} else {
									countFail++;
								}
								break;
							}
						}

					}
				} else {
					System.out.println("U should Enter the number between 0-100!");
					for (int j = 0; j < 100; j++) {
						System.out.println("Enter Your Java Score again:");
						double javaScore1 = scanner.nextDouble();
						if (javaScore1 > 0 && javaScore1 <= 100) {
							javaScore = javaScore1;
							System.out.println("Enter Your ACD Score:");
							AcdScore = scanner.nextDouble();
							if (AcdScore > 0 && AcdScore <= 100) {
								System.out.println("Enter Your SA Score:");
								SaScore = scanner.nextDouble();
								double total = javaScore + AcdScore + SaScore;
								System.out.println("total Score:" + total);
								double average = total / 3;
								System.out.println("Average:" + average);
								if (average >= 50 && average <= 100) {
									countPass++;
								} else {
									countFail++;
								}

							} else {

								System.out.println("U should Enter the number between 0-100!");
								int k = 0;
								while (k < 100) {
									System.out.println("Enter Your ACD Score again:");
									double AcdScore1 = scanner.nextDouble();
									if (AcdScore1 > 0 && AcdScore1 <= 100) {
										AcdScore = AcdScore1;
										System.out.println("Enter Your SA Score:");
										SaScore = scanner.nextDouble();
										if (SaScore > 0 && SaScore <= 100) {
											double total = javaScore + AcdScore + SaScore;
											System.out.println("total Score:" + total);
											double average = total / 3;
											System.out.println("Average:" + average);
											if (average >= 50 && average <= 100) {
												countPass++;
											} else {
												countFail++;
											}
											return;
										} else {
											System.out.println("U should Enter the number between 0-100!");
											int y = 0;
											do {
												System.out.println("Enter Your SA Score again:");
												double SaScore1 = scanner.nextDouble();
												if (SaScore1 > 0 && SaScore1 <= 100) {
													SaScore = SaScore1;
													double total = javaScore + AcdScore + SaScore;
													System.out.println("total Score:" + total);
													double average = total / 3;
													System.out.println("Average:" + average);
													if (average >= 50 && average <= 100) {
														countPass++;
													} else {
														countFail++;
													}
													break;
												}

											} while (y < 100);

										}

										break;
									}
								}

							}
							break;

						}

					}

				}
				System.out.println("One more student(y/n):");
				String answer = scanner.next();
				String answer1 = "";
				answer.toLowerCase();
				if (answer.equals("y")) {
					continue;
				} else if (answer.equals("n")) {
					break;
				} else {
					System.out.println("Please Input Y or N:");

					int again = 0;
					while (again < 100) {

						System.out.println("One more student(y/n):");
						answer1 = scanner.next();
						answer1.toLowerCase();
						if (answer1.equals("y") || answer1.equals("n")) {
							break;
						}

					}
					if (answer1.equals("y")) {
						continue;
					} else if (answer1.equals("n")) {
						break;
					}

					break;
				}

			}
			System.out.println("Total Student:" + (i + 1));
			System.out.println("Pass:" + countPass);
			System.out.println("Fail:" + countFail);

		} else {
			for (int h = 0; h <= 2; h++) {

				if (!(userName.equals("siengly")) && password.equals("su23")) {
					System.out.println("Wrong" + (h + 1) + ":" + "Incorrect UserName!");
					if (h == 2) {

						System.out.println("Your Account is lock forever!");
						break;
					}
					System.out.println("Enter Your UserName:");
					String userName1 = scanner.nextLine();
					userName1.toLowerCase();
					System.out.println("Enter Your Password:");
					String password1 = scanner.nextLine();
					password1.toLowerCase();
					userName = userName1;
					password = password1;
					
					continue;

				}
				if (!(password.equals("su23")) && userName.equals("siengly")) {
					System.out.println("Wrong" + (h + 1) + ":" + "Incorrect Password!");
					if (h == 2) {

						System.out.println("Your Account is lock forever!");
						break;
					}
					System.out.println("Enter Your UserName:");
					String userName1 = scanner.nextLine();
					userName1.toLowerCase();
					System.out.println("Enter Your Password:");
					String password1 = scanner.nextLine();
					password1.toLowerCase();
					userName = userName1;
					password = password1;
					
					continue;
				}
				if (!(password.equals("su23") && userName.equals("siengly"))) {
					System.out.println("Wrong" + (h + 1) + ":" + "Incorrect Both of them!");
					if (h == 2) {

						System.out.println("Your Account is lock forever!");
						break;
					}
					System.out.println("Enter Your UserName:");
					String userName1 = scanner.nextLine();
					userName1.toLowerCase();
					System.out.println("Enter Your Password:");
					String password1 = scanner.nextLine();
					password1.toLowerCase();
					userName = userName1;
					password = password1;
					
					continue;
				}
				

			}

		}

	}

}
