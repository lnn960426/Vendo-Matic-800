package com.techelevator;

import java.io.File;
import java.math.BigDecimal;
import java.util.Scanner;

public class Application {
	public static void main(String[] args){

		Application app = new Application();
		app.run();

	}


	static File inventoryFile = new File("vendingmachine.csv");
	public void run() {
		BigDecimal placeHolder = new BigDecimal(1);
		String purchaseChoice = "";
		BigDecimal itemPrice = new BigDecimal(0);
		logGenerator logFile = new logGenerator();

		Scanner keyboardInput = new Scanner(System.in);
		String userChoice;

		//inventory class
		Inventory newStuff = new Inventory();

		//balance transaction class
		balanceTransaction management = new balanceTransaction();

//		//message class
//
//		System.out.println("\nWelcome to Vendo-Matic 800!");
//
//		System.out.println("(1) Display Vending Machine Items");
//		System.out.println("(2) Purchase");
//		System.out.println("(3) Exit");
//		System.out.println("(4) Print out sales report (hidden)");
//
//		System.out.println("What would you like to do?");
//		userChoice = keyboardInput.nextLine();


		// the selection

		while (true) {
			System.out.println("\nWelcome to Vendo-Matic 800!");

			System.out.println("(1) Display Vending Machine Items");
			System.out.println("(2) Purchase");
			System.out.println("(3) Exit");
			System.out.println("(4) Print out sales report");

			System.out.println("What would you like to do?");
			userChoice = keyboardInput.nextLine();

			switch (userChoice) {
				case ("1"):
					newStuff.displayItems(inventoryFile);
					break;

				case ("2"):
					boolean purchaseMenu = true;
					while(purchaseMenu) {
						System.out.println("\n(1) Feed money");
						System.out.println("(2) Select product");
						System.out.println("(3) Finish Transaction");

						String userInput = keyboardInput.nextLine();
						switch (userInput) {
							case ("1"):
								System.out.println("Current money provided: $" + management.getCurrentBalance());
								management.insertMoneyLoop();
								break;

							case ("2"):
								//Slot Number message
								System.out.println("Please enter the slotNumber");
								purchaseChoice = keyboardInput.nextLine().toUpperCase();
								// deduct the current balance method from balance class
								management.deductBalance(itemPrice);
								logFile.generateLog(management.getCurrentBalance(), purchaseChoice, inventoryFile, itemPrice);

							case ("3"):


								//Purchase success message
								System.out.println("Purchase successful!");

								//Item message
								newStuff.itemMessageDisplay(purchaseChoice);

								System.out.println("Your remaining balance: $" + management.getCurrentBalance());
								// return change
								management.returnChange();
								purchaseMenu = false;
								logFile.generateLog(management.getCurrentBalance(), purchaseChoice, inventoryFile, itemPrice);
								break;
						}
					}

				case ("3"):
					System.out.println("The machine is done. Thank you.");
					System.exit(0);
					break;

				case ("4"):
					//logGenerator logFile = new logGenerator();
					//logFile.generateLog(management.getCurrentBalance(), purchaseChoice, inventoryFile, itemPrice);
					System.out.println("this is the sales report");
					break;
			}
		}
	}
	}










