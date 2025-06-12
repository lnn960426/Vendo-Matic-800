package com.techelevator;

import java.io.File;

public class Application {

	static File inventoryFile = new File("vendingmachine.csv");
	public static void main(String[] args) {
		System.out.println("Welcome to Vendo-Matic 800!");

		System.out.println("(1) Display Vending Machine Items");
		System.out.println("(2) Purchase");
		System.out.println("(3) Exit" );
		System.out.println("(4) Print out sales report (hidden)");

		Inventory newStuff = new Inventory();
		newStuff.getInventory(inventoryFile);
	}
}
