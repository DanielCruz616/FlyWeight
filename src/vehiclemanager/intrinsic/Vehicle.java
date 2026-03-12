/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclemanager.intrinsic;
import vehiclemanager.extrinsic.ChangingVehicle;

public class Vehicle {
    private String licensePlate;
    private String brand;
    private String model;
    private String color;

    public Vehicle() {
        
    }

    public String getLicensePlate() {
        return licensePlate;
    }
    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public String getModel() {
        return model;
    }        
    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    // Muestra el estado del vehículo (análogo a Tree.show(ChangingTree))
    public void show(ChangingVehicle state) {
        System.out.println(
            " Posición: (" + state.getX() + ", " + state.getY() + ")" +
            " Velocidad: " + state.getSpeed()
        );
    }
}