/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritanceandsuper;

/**
 *
 * @author HP1048 G3
 */
public class Vehicle {
     int speed;
     String brand;
    //constructor
     public Vehicle (int speed, String brand){
     this.speed = speed;
     this.brand = brand;
     }
     
    public void describe(){
       // int distance = 0;
        
        //int time = 0;
        //speed = distance / time;
        System.out.println("The car speed in km/h is: " + speed + "km/h");
        System.out.println("The Brand of the Car is: " + brand);
        
       //return speed;
    }
    
}
