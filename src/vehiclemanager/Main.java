/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehiclemanager;

import vehiclemanager.extrinsic.Position;

/**
 *
 * @author DANIE
 */
public class Main {

    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        Position rapido = new Position(200, 200,60);
        Position lento = new Position(20, 20,20);
        Position maso = new Position(100, 100,40);

        Company company = new Company();

        for (int i = 0; i < 40000000; i++) {
            company.CreateVehicle();
        }

        company.changePosition(rapido);
        company.changePosition(lento);
        company.changePosition(maso);
        

        // Convert bytes to megabytes for readability
        long totalMemoryMB = runtime.totalMemory() / (1024 * 1024);
        long freeMemoryMB = runtime.freeMemory() / (1024 * 1024);
        long maxMemoryMB = runtime.maxMemory() / (1024 * 1024);
        long usedMemoryMB = totalMemoryMB - freeMemoryMB;
 
        System.out.println("Memory Usage (MB):");
        System.out.println("Total: " + totalMemoryMB);
        System.out.println("Free: " + freeMemoryMB);
        System.out.println("Used: " + usedMemoryMB);
        System.out.println("Max: " + maxMemoryMB);
    }
    
}
