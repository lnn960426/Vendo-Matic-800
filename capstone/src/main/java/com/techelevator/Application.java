package com.techelevator;

import java.io.File;
import java.math.BigDecimal;
import java.util.Scanner;

public class Application {
	boolean itemInStock;

	public final String displayItem = "1";
	public final String makePurchase = "2";
	public final String exitNow = "3";
	public final String hiddenMenu = "4";

	public static void main(String[] args){

		Application app = new Application();
		app.run();

	}


	static File inventoryFile = new File("vendingmachine.csv");
	public void run(){

		Scanner keyboardInput = new Scanner(System.in);
		String userChoice;

		//inventory class
		Inventory newStuff = new Inventory();

		//balance transaction class
		balanceTransaction management = new balanceTransaction();

			System.out.println("Welcome to Vendo-Matic 800!");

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

				case ("2"):
					//Slot Number message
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
					System.out.println("Your remaining balance: $" + management.getCurrentBalance());
					// return change
					management.returnChange();
					break;

				case ("3"):
					System.out.println("The machine is done. Thank you.");
					break;

				case ("4"):
					System.out.println("this is the sales report");
			}
		}
	}










