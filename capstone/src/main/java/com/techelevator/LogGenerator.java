package com.techelevator;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


public class LogGenerator {


    public LogGenerator() {

    }

    public void generateLog(BigDecimal balance, String purchaseChoice, File inventoryFile, BigDecimal itemPrice) {
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        try {
            String line;
            List<String> fileInput = new ArrayList<>();
            File logFile = new File("log.txt");
            logFile.createNewFile();


            try (PrintWriter logPrinter = new PrintWriter(logFile)) {
                logPrinter.print(formatDate);
                logPrinter.print(" " + balance);
                logPrinter.print(itemPrice);
                logPrinter.print(purchaseChoice);


            } catch (FileNotFoundException e) {
                System.out.println("File does not exist");
            }
        } catch (IOException e) {
            System.out.println("File failed to create");
            }
    }
}

