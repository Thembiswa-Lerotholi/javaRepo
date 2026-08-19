/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classesandencapsulation;

/**
 *
 * @author HP1048 G3
 */
public class Student {
     private String studentNumber;
        private String name;
        private String programme;
        private double averageMark;
        
        //construtor
        public Student(String studentNumber, String name, String programme){
               this.studentNumber = studentNumber;
               this.name = name;
               this.programme = programme;              
        }
        public String getStudentNumber(){
               return studentNumber;
        }
        public String getName(){
               return name;
        }
        public String getProgramme(){
               return programme;
        }
        public double getAverageMark(){
               return averageMark;
        }
        public void setAverageMark(double averageMark){
            if(averageMark < 0 || averageMark > 100){
               throw new IllegalArgumentException(
                  "Average mark must be between 0 and 100."
               );
            }
            this.averageMark = averageMark;
        }
        public boolean hasPassed(){
            return averageMark >= 50;
            
        }   
        public void displayDetails(){
            System.out.println("=============================");
            System.out.println("      STUDENT RECOREDS       ");
            System.out.println("=============================");
           System.out.println("Student Number: " + studentNumber);
           System.out.println("Name: " + name);
           System.out.println("Programme: " + programme);
           System.out.println("Average Mark: " + averageMark);
        }
}
