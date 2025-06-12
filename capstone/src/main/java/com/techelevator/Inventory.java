package com.techelevator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

public class Inventory {
    List<String> fileInput = new ArrayList<>();
    private final Scanner userInput = new Scanner(System.in);
    Map<String, Integer> inventoryCount = new HashMap<>();
    Integer count = 5;


    public Inventory() {

    }

    public void getInventory(File inventoryFile, String userChoice) {
        String line;
        //System.out.println("Please enter the slotNumber");
        //String userChoice = userInput.nextLine().toUpperCase();



        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);


                String[] parts = line.split("\\|");

                String slotNumber = parts[0];
                inventoryCount.put(slotNumber, count);
                String itemName = parts[1];
                BigDecimal price = new BigDecimal(parts[2]);


                if (userChoice.equals(slotNumber)) {
                    System.out.println("You selected: " + itemName);
                    System.out.println("The Price: $" + price);
                    inventoryCount.put(slotNumber,count--);
                    System.out.println("There are " + inventoryCount.get(slotNumber) + "left");
                }

                System.out.println("would you like to buy this item?");

            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());

        }  //System.out.println(fileInput);

    }

    public void displayItems(File inventoryFile) {
        String line;
        //System.out.println("Make your choice");
        //String userChoice = userInput.nextLine().toUpperCase();
        boolean valid;
        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);

                String[] parts = line.split("\\|");

                String slotNumber = parts[0];
                String itemName = parts[1];
                BigDecimal price = new BigDecimal(parts[2]);


                System.out.println(slotNumber + " " + itemName + " " + price);

            }
        }catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());
        }

        }

    }