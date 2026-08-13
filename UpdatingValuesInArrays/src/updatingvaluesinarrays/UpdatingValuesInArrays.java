/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package updatingvaluesinarrays;

/**
 *
 * @author HP1048 G3
 */
public class UpdatingValuesInArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        
        //number of rows and columns of an array
       int n = 2;
        int m = 2;
        
        int[][] arr = new int[n][m];
        int it = 1;
        
        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                arr[i][j] = it;
            it++;
            }
            
        }
        
        for (int i = 0; i < n; i++){
            for(int j = 0; j < m; j++)
            System.out.print(arr[i][j] + " ");
            System.out.println();
       }
       
    }
    
}
