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
    boolean itemInStock;

    public Inventory() {

    }

    // Option 1: menu display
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


    //option 2: Purchase item
    public BigDecimal getInventory(File inventoryFile, String userChoice,boolean itemInStock) {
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

                if(itemInStock = false){
                    System.out.println("The item you trying to purchase is OUT OF STOCK");
                }


                if (userChoice.equals(slotNumber)) {
                    System.out.println("You selected: " + itemName);
                    System.out.println("The Price: $" + price);
                    inventoryCount.put(slotNumber,inventoryCount.get(slotNumber)-1);
                    System.out.println("There are " + inventoryCount.get(slotNumber) + " left");
                    return price;
                }

            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());

        }        //System.out.println(fileInput);
        return null;
    }

        //message display
        public void itemMessageDisplay( String userChoice) {

                    //item message
                    itemMessage candyMessage = new candy();
                    if(userChoice.contains("A")){
                        System.out.println(candyMessage.itemDispenseMessage());
                    } else if (userChoice.contains("B")) {
                        itemMessage chipMessage = new chips();
                        System.out.println(chipMessage.itemDispenseMessage());
                    } else if (userChoice.contains("C")) {
                        itemMessage drinkMessage = new drink();
                        System.out.println(drinkMessage.itemDispenseMessage());
                    } else if (userChoice.contains("D")) {
                        itemMessage gumMessage = new gum();
                        System.out.println(gumMessage.itemDispenseMessage());
                    }

                }

            }






