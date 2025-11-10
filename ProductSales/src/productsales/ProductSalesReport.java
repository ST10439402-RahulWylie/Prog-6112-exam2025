/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productsales;

/**
 *
 * @author rahul
 */
public class ProductSalesReport {
       
    public static void main(String[] args) {
        // Product sales data: [years][quarters]
        // Year 1: Q1=300, Q2=150, Q3=700
        // Year 2: Q1=250, Q2=200, Q3=600
        int[][] productSales = {
            {300, 150, 700},
            {250, 200, 600}
        };
        
        // Create ProductSales object
        ProductSales sales = new ProductSales();
        
        // Calculate values
        int total = sales.TotalSales(productSales);
        double average = sales.AverageSales(productSales);
        int max = sales.MaxSale(productSales);
        int min = sales.MinSale(productSales);
        
        // Display report
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("============================");
        System.out.println("Total sales:    " + total);
        System.out.println("Average sales:  " + (int)Math.round(average));
        System.out.println("Maximum sale:   " + max);
        System.out.println("Minimum sale:   " + min);
        System.out.println("============================");
    }
}
