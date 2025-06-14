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

    public boolean itemExists(String slotNumber){
        return inventoryCount.containsKey(slotNumber);

    }

    public boolean itemSoldOut(String slotNumber){
        return inventoryCount.get(slotNumber) == 0;
    }

    // Option 1: menu display
    public void displayItems(File inventoryFile) {
        String line;

        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);

                String[] parts = line.split("\\|");

                String slotNumber = parts[0];
                String itemName = parts[1];
                BigDecimal price = new BigDecimal(parts[2]);
                //inventoryCount.put(slotNumber, count);

                //only restock each time the application run, so the count will went down when make purchase
                if(!inventoryCount.containsKey(slotNumber)){
                    inventoryCount.put(slotNumber,count);
                }

                // Stock status
                int qty = inventoryCount.get(slotNumber);
                String stockStatus;

                if(qty == 0) {
                    stockStatus = "SOLD OUT";
                } else {
                    stockStatus = "qty: " + qty;
                }

                System.out.println(slotNumber + " " + itemName + " " + price + " " + stockStatus);
            }
        }catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());
        }
    }


    //option 2: Purchase item
    public BigDecimal getInventory(File inventoryFile, String userChoice) {
        String line;

        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);

                String[] parts = line.split("\\|");

                String slotNumber = parts[0];
                String itemName = parts[1];
                BigDecimal price = new BigDecimal(parts[2]);

                if(!inventoryCount.containsKey(slotNumber)){
                    inventoryCount.put(slotNumber,count);
                }

                if (userChoice.equals(slotNumber)) {
                    //inventoryCount.put(slotNumber,inventoryCount.get(slotNumber)-1);
                    return price;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());

        }        //System.out.println(fileInput);
        return null;
    }


        //purchase item name
        public String getItemName(File inventoryFile, String slotNumber) {
            try (Scanner rawInput = new Scanner(inventoryFile)) {
                while (rawInput.hasNextLine()) {

                    String[] parts = rawInput.nextLine().split("\\|");
                    if(parts[0].equalsIgnoreCase(slotNumber)){
                        return parts[1];
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found " + e.getMessage());

            }
            return "Unknown item";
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






