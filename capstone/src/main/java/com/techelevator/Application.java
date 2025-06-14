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
		//BigDecimal itemPrice = new BigDecimal(0);
		//BigDecimal placeHolder = new BigDecimal(1);

		LogGenerator logFile = new LogGenerator();

		Scanner keyboardInput = new Scanner(System.in);
		String userChoice;
		String purchaseChoice = "";

		//inventory class
		Inventory newStuff = new Inventory();

		//balance transaction class
		BalanceTransaction management = new BalanceTransaction();

		// Main menu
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
					System.out.println("press ANYKEY to return to the main menu");
					keyboardInput.nextLine();
					break;

					// Purchase Menu
				case ("2"):
					boolean purchaseMenu = true;
					while(purchaseMenu) {
						System.out.println("\n(1) Feed money");
						System.out.println("(2) Select product");
						System.out.println("(3) Finish Transaction");
						String userInput = keyboardInput.nextLine();

						//Feed Money
						switch (userInput) {
							case ("1"):
								management.insertMoneyLoop();
								break;

							//Select product
							case ("2"):
								System.out.println("Please enter the slotNumber");
								purchaseChoice = keyboardInput.nextLine().toUpperCase();

								//load inventory
								BigDecimal itemPrice = newStuff.getInventory(inventoryFile,purchaseChoice);

								// check if the balance is enough to purchase
								if(management.getCurrentBalance().compareTo(itemPrice) < 0) {
									System.out.println("Insufficient balance!" + " The due amount is:" + "[$" + itemPrice + "]" + " Please insert more money");
									break;
								}

								//check invalid slot number condition
								if(!newStuff.itemExists(purchaseChoice)) {
									System.out.println("This is a invalid slot number.");
									break;
								}

								// check sold out condition
								if (newStuff.itemSoldOut(purchaseChoice)) {
									System.out.println("Sorry, this item is SOLD OUT");
									break;
								}

								//check null
								if(itemPrice == null ){
									System.out.println("Sorry, issue loading price");
									break;
								}

								//qty - 1 if the payment went successful
								int currentQty = newStuff.inventoryCount.get(purchaseChoice);
								newStuff.inventoryCount.put(purchaseChoice,currentQty -1 );

								// if all check passed, deduct the current balance method from balance class
								management.deductBalance(itemPrice);

								logFile.generateLog(management.getCurrentBalance(), purchaseChoice, inventoryFile, itemPrice);
								break;

							case ("3"):
								//Purchase success message
								String itemName = newStuff.getItemName(inventoryFile,purchaseChoice);

								System.out.println("Purchase successful!");
								System.out.println("Enjoy your " + itemName + " XD!");

								//Item message
								newStuff.itemMessageDisplay(purchaseChoice);

								// return change
								management.returnChange();

								purchaseMenu = false;

								//logFile.generateLog(management.getCurrentBalance(), purchaseChoice, inventoryFile, itemPrice);
								break;
						}
					}

					break;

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










