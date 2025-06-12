package com.techelevator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Inventory {



    public Inventory(){

    }


    public void getInventory(File inventoryFile){
        List<String> fileInput = new ArrayList<>();
        String line;
        try (Scanner rawInput = new Scanner(inventoryFile)) {
            while (rawInput.hasNextLine()) {
                line = rawInput.nextLine();
                fileInput.add(line);
            }

        } catch (FileNotFoundException e){
            System.out.println("file not found");
        }
        System.out.println(fileInput);
    }
}
