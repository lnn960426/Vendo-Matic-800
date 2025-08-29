🥤 Vendo-Matic-800 (Module 1 Capstone)
# Vendo-Matic 800 — Vending Machine Simulator

## 📖 Overview
A Java console application simulating the **Vendo-Matic 800** vending machine.  
Customers can view inventory, purchase products, feed money, and receive change.  
The system tracks transactions in a log file and generates sales reports.

## ✨ Features
- Display vending machine inventory with product codes, prices, and remaining quantity
- Purchase flow:
  - Feed money in whole dollar amounts
  - Select products by code
  - Dispense items with fun messages (`Crunch Crunch, Yum!`, etc.)
  - Return change in quarters, dimes, and nickels
- Automatically restock on startup
- Logging of all transactions to `Log.txt`
- Hidden menu option to generate **Sales Report**
- Unit tests for core logic

## 🛠️ Tech Stack
- Java 11  
- File I/O (CSV input / pipe-delimited logs)  
- JUnit for testing  

## ▶️ How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/lnn960426/Vendo-Matic-800.git
   cd Vendo-Matic-800


Open in IntelliJ IDEA

Run the main application (VendingMachineCLI)

📂 Sample Data

Input file: vendingmachine.csv

Output file: Log.txt, SalesReport-<timestamp>.txt
