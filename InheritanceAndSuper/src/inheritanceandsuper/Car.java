/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritanceandsuper;

/**
 *
 * @author HP1048 G3
 */
public class Car extends Vehicle {
         int doors;
        
         
          public Car (int speed, String brand, int doors){     
     this.doors = doors;
     super(speed, brand);
    }
       @Override
      public void describe(){
          super.describe();
          System.out.println("It has" + doors + "doors");
       }
    
}
