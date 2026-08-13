/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2d.array.userinput;

/**
 *
 * @author HP1048 G3
 */
import java.util.Scanner;
public class ArrayUserInput {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        System.out.print("Please enter the size rows: ");
        int row = input.nextInt();
        System.out.print("Enter the number of columns:");
        int col = input.nextInt();
        int[][] arr = new int[row][col];
        
        System.out.print("Enter the elements of the array: ");
        
        for (int i = 0; i < row; i++){
            for (int j = 0; j < col; j++){
            arr[i][j] = input.nextInt();
            }
        }
        
        System.out.println("The elements of the array are: ");
        
        for (int i = 0; i < row; i++){
            for (int j = 0; j < col; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        input.close();
    }
    
}
