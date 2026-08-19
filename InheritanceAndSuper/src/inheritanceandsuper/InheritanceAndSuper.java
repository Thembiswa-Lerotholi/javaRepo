/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inheritanceandsuper;

/**
 *
 * @author HP1048 G3
 */
public class InheritanceAndSuper {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle(200, "FERRARI");
        vehicle.describe();
        System.out.println();
        Car car = new Car(200, "FERRARI", 4);
        car.describe();
        System.out.println();
        SportsCar sCar = new SportsCar(200, "FERRARI", 4, true);
        sCar.describe();
    }
  }   

    

