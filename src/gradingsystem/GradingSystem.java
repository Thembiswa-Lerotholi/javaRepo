/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gradingsystem;

/**
 *
 * @author HP1048 G3
 */
import java.util.Scanner;
public class GradingSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grade;
        String subject;
        System.out.print("Please enter the Subject: ");
        subject = sc.nextLine();
        System.out.print("Please enter a marks you achieved: ");
        grade = sc.nextInt();
        if (grade < 0 || grade >100){
           System.out.println("You entered an invalid marks, enter a grade between 0 and 100!");
        } else if ( grade >= 90 && grade <= 100){
           System.out.println(grade + " = A");
        } else if (grade >= 80 && grade <=89){
           System.out.println(grade + " = B");
        }else if (grade >= 70 && grade <= 79){
            System.out.println(grade + " = C");
        }else if (grade >= 60 && grade <= 69){
            System.out.println(grade + " = D");
        } else {
            System.out.println(grade + " = F");
        }
    }
    
}
