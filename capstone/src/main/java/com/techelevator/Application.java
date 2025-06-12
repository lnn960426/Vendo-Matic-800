package com.techelevator;

import java.io.File;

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
		System.out.println("Welcome to Vendo-Matic 800!");

		System.out.println("(1) Display Vending Machine Items");
		System.out.println("(2) Purchase");
		System.out.println("(3) Exit" );
		System.out.println("(4) Print out sales report (hidden)");

		//System.out.println("What would you like to do?");


		Inventory newStuff = new Inventory();
		newStuff.displayItems(inventoryFile);

		newStuff.getInventory(inventoryFile);




	}
}
