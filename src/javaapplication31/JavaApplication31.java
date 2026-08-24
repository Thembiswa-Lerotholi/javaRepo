/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication31;

/**
 *
 * @author HP1048 G3
 */
import java.util.Scanner;
public class JavaApplication31 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] product = new String[] {"Bread", "Milk", "Cereal", "Chicken", "Juice"};
        int[] stock = new int[] {20, 15, 10, 8, 25};
        int choice;
        int quantity;
       boolean isLowStock;
        
        do{
             System.out.printf("%-10s %-10s%n", "PRODUCT", "STOCK");
            System.out.println("================================");
            for (int i = 0; i < product.length; i++){
               System.out.printf("%d. %-10s %-10d%n", (i + 1),product[i], stock[i]);
               
               System.out.println("================================");
            }
            System.out.println("Enter a product choice: ");
           choice = sc.nextInt();
           if (choice == 0){
              break;
           }
           System.out.println("Enter quantity corresponding to stock: ");
           quantity = sc.nextInt();
           
           
   
             if (quantity > stock[choice]){
                System.out.println("Surpassed the available stock for item ." + choice);
             }else if (quantity <= stock[choice]){
                
               stock[choice - 1] = stock[choice - 1] - quantity;
             
              int itemsSold = 0;
              itemsSold += quantity; 
              System.out.println("Items sold: " + product[choice - 1] + ": " + quantity);
              System.out.println("Update stock: " + product[choice - 1] + ": " + stock[choice - 1]);
        }
             if (stock[choice - 1] < 5){
              isLowStock = true;
              System.out.println("Stock quantity is lower than five. Please restock!");
             }
        }while (choice != 0);
        
       
    }
    
}
