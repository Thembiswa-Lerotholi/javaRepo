/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package classesandencapsulation;

/**
 *
 * @author HP1048 G3
 */

public class ClassesAndEncapsulation {

 
    public static void main(String[] args) {
        
        Student student = new Student("2026/001", "Thabo Mokoena", "Bachelor of Computer Applications");
        student.setAverageMark(85.5);
        student.displayDetails();
        System.out.println("Passed: " + student.hasPassed());
    }  
}

