package vehiclemanager;

import java.util.ArrayList;
import vehiclemanager.extrinsic.ChangingVehicle;
import vehiclemanager.extrinsic.Position;
import vehiclemanager.intrinsic.Vehicle;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DANIE
 */
public class Company {
    private ChangingVehicle changingCompany;
    private ArrayList<Vehicle> company;
    public long totalMemoryMB;

          
    public Company(){
        this.changingCompany = new ChangingVehicle();
        this.company = new ArrayList<>();
    }
          
    public void CreateVehicle(){
        Vehicle vehicle = new Vehicle();
          company.add(vehicle);
    }
          
    public void changePosition(Position type){
        this.changingCompany.setX(type.getX());
        this.changingCompany.setY(type.getY());
        this.changingCompany.setSpeed(type.getSpeed());
    }

    // Muestra el estado de cada vehiculo
    public void showCompany(){
        for(Vehicle vehicle : company){
            vehicle.show(changingCompany);
        }
    }

    public ArrayList<Vehicle> getCompany() {
        return company;
    }
}
