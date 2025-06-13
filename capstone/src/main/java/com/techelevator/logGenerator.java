package com.techelevator;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class logGenerator {

    public logGenerator(){

    }
    public void generateLog(BigDecimal balance, String purchaseChoice, File inventoryFile, BigDecimal itemPrice){
        LocalDate date = LocalDate.now();
        try {
            File logFile = new File("log.txt");
            logFile.createNewFile();

            try(PrintWriter logPrinter = new PrintWriter(logFile)){
                logPrinter.print(date);
                logPrinter.print(balance);
                logPrinter.print(purchaseChoice);



            }catch (FileNotFoundException e){
                System.out.println("File does not exist");
            }
        }catch (IOException e){
            System.out.println("File failed to create");
        }
    }


}
