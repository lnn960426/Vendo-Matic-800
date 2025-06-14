package com.techelevator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class SalesReport {

    public SalesReport() {

    }

    public void printSalesReport(List sales){
        //Determine and format date/time
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = dateTime.format(formatDate);
        //Map<String, Integer> reportSales = sales;

        try{
            String reportName = "report.txt";

            File reportFile = new File(reportName);
            reportFile.createNewFile();


            try(FileWriter reportPrinter = new FileWriter(reportFile)){
                reportPrinter.write(sales.toString());

            }

        }catch (IOException e){

        }
    }
}
