package com.techelevator;

import java.io.File;
import java.util.Scanner;

public class Application {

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
		Inventory newStuff = new Inventory();
		balanceTransaction management = new balanceTransaction();

		System.out.println("Welcome to Vendo-Matic 800!");

		System.out.println("(1) Display Vending Machine Items");
		System.out.println("(2) Purchase");
		System.out.println("(3) Exit" );
		System.out.println("(4) Print out sales report (hidden)");

		System.out.println("What would you like to do?");
		userChoice = keyboardInput.nextLine();

		switch (userChoice){
			case ("1"):
				newStuff.displayItems(inventoryFile);

			case ("2"):
				System.out.println("Please enter the slotNumber");
				String purchaseChoice = keyboardInput.nextLine().toUpperCase();
				newStuff.getInventory(inventoryFile, purchaseChoice);
				management.addMoney();
				break;
			case ("3"):
				System.out.println("The machine is done.  Thank you.");

			case("4"):
				System.out.println("this is the sales report");
		}
	}








	}

