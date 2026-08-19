/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritanceandsuper;

/**
 *
 * @author HP1048 G3
 */
public class SportsCar extends Car {
           boolean turboEnabled;
           
           public SportsCar (int speed, String brand, int doors, boolean turboEnabled){
             this.turboEnabled = turboEnabled;
             super(speed, brand, doors);
           }
           @Override
           public void describe(){
               super.describe();
           if(turboEnabled){
               turboEnabled = true;
               System.out.println("[TURBO]");
               
           }
      }
          
            }
    
