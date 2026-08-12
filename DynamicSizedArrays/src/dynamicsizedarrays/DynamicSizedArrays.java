/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dynamicsizedarrays;

/**
 *
 * @author HP1048 G3
 */
import java.util.ArrayList;
public class DynamicSizedArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(15);
        arr.add(20);
        arr.add(25);
        arr.add(30);
        
        System.out.println("The array elements are: ");
        for (int num : arr){
           System.out.println(num + " ");
        }
    }
    
}
