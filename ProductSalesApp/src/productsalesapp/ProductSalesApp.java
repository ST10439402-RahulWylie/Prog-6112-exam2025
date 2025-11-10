/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsalesapp;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author rahul
 */

 import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
public class ProductSalesApp {
    private static ProductSales productSales = new ProductSales();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n====== PRODUCT SALES MENU ======");
            System.out.println("1. Load Product Data");
            System.out.println("2. Display Sales Summary");
            System.out.println("3. Save Data to File");
            System.out.println("4. Clear Data");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    productSales.loadSalesData();
                    break;

                case 2:
                    displaySummary();
                    break;

                case 3:
                    saveDataToFile();
                    break;

                case 4:
                    productSales = new ProductSales();
                    System.out.println("Data cleared successfully.");
                    break;

                case 5:
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }

    // Displays calculated results
    private static void displaySummary() {
        try {
            productSales.displaySalesTable();
            System.out.println("\n=== SALES SUMMARY ===");
            System.out.println("Total Sales: " + productSales.getTotalSales());
            System.out.println("Average Sales: " + productSales.getAverageSales());
            System.out.println("Sales Over Limit: " + productSales.getSalesOverLimit());
            System.out.println("Sales Under Limit: " + productSales.getSalesUnderLimit());
            System.out.println("Years Processed: " + productSales.getYearsProcessed());
        } catch (Exception e) {
            System.out.println("No data available. Please load sales data first.");
        }
    }

    // Saves data to file
    private static void saveDataToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("sales_report.txt"))) {
            writer.println("=== PRODUCT SALES REPORT ===");
            writer.println("Total Sales: " + productSales.getTotalSales());
            writer.println("Average Sales: " + productSales.getAverageSales());
            writer.println("Sales Over Limit: " + productSales.getSalesOverLimit());
            writer.println("Sales Under Limit: " + productSales.getSalesUnderLimit());
            writer.println("Years Processed: " + productSales.getYearsProcessed());
            writer.flush();
            System.out.println("Data successfully saved to sales_report.txt.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Please load data before saving.");
        }
    }
}



            
    
    

