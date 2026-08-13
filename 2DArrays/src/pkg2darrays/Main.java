/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2darrays;

/**
 *
 * @author HP1048 G3
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int[][] array = { { 1, 2 }, { 3, 4 } };
       
       for (int i = 0; i < 2; i++){
           for (int j = 0; j < 2; j++)
               System.out.print(array[i][j] + " ");
           System.out.println();       
           
       }
    }
    
}
