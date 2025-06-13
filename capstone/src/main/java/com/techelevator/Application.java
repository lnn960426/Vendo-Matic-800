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
	public void run(){
		BigDecimal placeHolder = new BigDecimal(1);
		String purchaseChoice = "";
		BigDecimal itemPrice = new BigDecimal(0);

		Scanner keyboardInput = new Scanner(System.in);
		String userChoice;

		//inventory class
		Inventory newStuff = new Inventory();

		//balance transaction class
		balanceTransaction management = new balanceTransaction();

		//message class

			System.out.println("\nWelcome to Vendo-Matic 800!");

			System.out.println("(1) Display Vending Machine Items");
			System.out.println("(2) Purchase");
			System.out.println("(3) Exit");
			System.out.println("(4) Print out sales report (hidden)");

			System.out.println("What would you like to do?");
			userChoice = keyboardInput.nextLine();


			// the selection
			switch (userChoice) {
				case ("1"):
					newStuff.displayItems(inventoryFile);
					this.run();
				case ("2"):
					System.out.println("\n(1) Feed money");
					System.out.println("(2) Select product");
					System.out.println("(3) Finish Transaction");
					String userInput = keyboardInput.nextLine();

					switch (userInput){
						case ("1"):
							System.out.println("Current money provided: $" + management.getCurrentBalance());
							management.insertMoney(placeHolder);
							if (management.getCurrentBalance() == BigDecimal.ZERO){
								management.insertMoney(placeHolder);
							}
							System.out.println("Current money provided: $" + management.getCurrentBalance());

						case ("2"):
							//Slot Number message
							System.out.println("Please enter the slotNumber");
							purchaseChoice = keyboardInput.nextLine().toUpperCase();

						case ("3"):
							// deduct the current balance method from balance class
							management.deductBalance(itemPrice);

							//Purchase success message
							System.out.println("Purchase successful!");

							//Item message
							newStuff.itemMessageDisplay(purchaseChoice);

							System.out.println("Your remaining balance: $" + management.getCurrentBalance());
							// return change
							management.returnChange();
							break;
					}


					/*//Slot Number message
					System.out.println("Please enter the slotNumber");
					String purchaseChoice = keyboardInput.nextLine().toUpperCase();
					// the inventory status, including file,purchase choice and item in stock
					BigDecimal itemPrice = newStuff.getInventory(inventoryFile,purchaseChoice,true);
					System.out.println("Price: $" + itemPrice);

					// insert money method from balance class
					management.insertMoney(itemPrice);

					// deduct the current balance method from balance class
					management.deductBalance(itemPrice);

					//Purchase success message
					System.out.println("Purchase successful!");

					//Item message
					newStuff.itemMessageDisplay(purchaseChoice);

					System.out.println("Your remaining balance: $" + management.getCurrentBalance());
					// return change
					management.returnChange();
					break;
*/
				case ("3"):
					System.out.println("The machine is done. Thank you.");
					break;

				case ("4"):
					System.out.println("this is the sales report");
			}
		}
	}










