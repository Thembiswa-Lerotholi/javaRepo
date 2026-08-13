/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package initializingarrays;

/**
 *
 * @author HP1048 G3
 */
public class InitializingArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
               int[][] arr;
       arr = new int [1][3];
       arr[0][0] = 3;
       arr[0][1] = 5;
       arr[0][2] = 7;      
       System.out.println("array[0][0] = " + arr[0][0]);
       System.out.println("array[0][1] = " + arr[0][1]);
       System.out.println("array[0][2] = " + arr[0][2]);
    }
    
}
