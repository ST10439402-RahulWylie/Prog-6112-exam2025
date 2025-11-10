/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productsalesapp;

import java.util.Scanner;

/**
 *
 * @author rahul
 */
public class ProductSales {
    private int[][] salesData;
    private final int SALES_LIMIT = 500;

    // Method to load data using the scanner
    public void loadSalesData() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of years: ");
        int years = input.nextInt();
        System.out.print("Enter number of products per year: ");
        int products = input.nextInt();

        salesData = new int[years][products];

        System.out.println("\nEnter sales data:");
        for (int i = 0; i < years; i++) {
            for (int j = 0; j < products; j++) {
                System.out.print("Year " + (i + 1) + ", Product " + (j + 1) + ": ");
                salesData[i][j] = input.nextInt();
            }
        }
    }

    public int getTotalSales() {
        int total = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    public double getAverageSales() {
        int total = getTotalSales();
        int count = 0;
        for (int[] year : salesData) {
            count += year.length;
        }
        return Math.round((double) total / count);
    }

    public int getSalesOverLimit() {
        int count = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale > SALES_LIMIT) count++;
            }
        }
        return count;
    }

    public int getSalesUnderLimit() {
        int count = 0;
        for (int[] year : salesData) {
            for (int sale : year) {
                if (sale <= SALES_LIMIT) count++;
            }
        }
        return count;
    }

    public int getYearsProcessed() {
        return salesData.length;
    }

    public void displaySalesTable() {
        System.out.println("\n=== SALES TABLE ===");
        for (int i = 0; i < salesData.length; i++) {
            System.out.print("Year " + (i + 1) + ": ");
            for (int j = 0; j < salesData[i].length; j++) {
                System.out.print(salesData[i][j] + "\t");
            }
            System.out.println();
        }
    }
}


