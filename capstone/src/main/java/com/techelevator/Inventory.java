package com.techelevator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Inventory {
    List<String> fileInput = new ArrayList<>();
    private final Scanner userInput = new Scanner(System.in);


    public Inventory() {

    }

    public void getInventory(File inventoryFile) {
        String line;
        System.out.println("Please enter the slotNumber");
        String userChoice = userInput.nextLine().toUpperCase();

        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);


                String[] parts = line.split("\\|");

                String slotNumber = parts[0];
                String itemName = parts[1];
                BigDecimal price = new BigDecimal(parts[2]);


                if (userChoice.equals(slotNumber)) {
                    System.out.println("You selected: " + itemName);
                    System.out.println("The Price: $" + price);
                }
                    break;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());

        }  //System.out.println(fileInput);

    }

    public void displayItems(File inventoryFile) {
        String line;
        System.out.println("Make your choice");
        String userChoice = userInput.nextLine().toUpperCase();

        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);

                String[] parts = line.split("\\|");

                String slotNumber = parts[0];
                String itemName = parts[1];
                BigDecimal price = new BigDecimal(parts[2]);

                if (userChoice.equals("1")) {
                    System.out.println(slotNumber + " " + itemName + " " + price);
                }else{
                    System.out.println("Please enter a valid number");
                }
                break;
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found " + e.getMessage());
        }

    }













}


