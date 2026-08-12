/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fixedsizedarrays;

/**
 *
 * @author HP1048 G3
 */
public class FixedSizedArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] array = new int[5]; //the number '5' in the square brackets determines the size of an array
        for (int i =0; i < array.length; i++) {
             array[i] = i+1;
        }
        System.out.println("The array elements are: ");
        for (int i = 0; i < array.length; i++){
            System.out.println(array[i] + " ");
        }
    }
    
}
