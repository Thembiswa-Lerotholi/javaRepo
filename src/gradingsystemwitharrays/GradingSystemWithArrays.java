/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gradingsystemwitharrays;

/**
 *
 * @author HP1048 G3
 */
import java.util.Scanner;
public class GradingSystemWithArrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      String[] studentNames = new String[5];
      int[] studentMarks = new int[5];
        
      double total = 0;
      double highest = 0;
      double lowest = 100;
      
      //       start  - end    - increment : 0 + 1
      for (int i =0; i < 2; i++){
          System.out.print("Enter student Name: "); 
          studentNames[i] = input.nextLine();
          
          // for loops need us to uderstamd the indices
          //machine counts starting with 0
          //index   humans      input names
          //0        1            Diney[0]
          //1        2             Diney Dieny[1]
          //2        3              Cherry[3]
          //3        4               Chuchya[4]
          //4        5                banedie[5]
          
          
          System.out.print("Enter Student Grades: ");
          studentMarks[i] = input.nextInt();
          input.nextLine(); // used to ignore the excess new line
          
          total += studentMarks[i];
          
          //find the highest grade
          if (studentMarks[i] > highest){
              highest = studentMarks[i];
          }
          
          //find the lowest grades
          
           if (studentMarks[i] < lowest){
              lowest = studentMarks[i];
          }
          
          System.out.println();// skips the line after input                                      
      }
      
      double average = total / 2;
      
      
      System.out.println("===========================");
      System.out.println("      STUDENT RECORDS      ");
      System.out.println("===========================");
      for(int i = 0; i < 2; i++){
          System.out.println("Student #" + (i + 1));
          System.out.println("Student Name: " + studentNames[i]);
          System.out.println("Student Marks: " + studentMarks[i]);
          
          //determine if a student passed or failed
          if(studentMarks[i] >= 75){
             System.out.println("Staus: PASSED");
             
          }else{
              System.out.println("Staus: FAILED"); 
          }
          
          //print the total
          System.out.println("Total Grade: " + total);
          
          //average
          System.out.println("Average: " + average);
          
          //highest
          System.out.println("Highest: " + highest);
          
          //lowest
          System.out.println("Lowest: " + lowest);
    }
    }
    
}
