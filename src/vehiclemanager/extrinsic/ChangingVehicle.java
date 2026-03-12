/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclemanager.extrinsic;

/**
 *
 * @author DANIE
 */
public class ChangingVehicle {
    private float x;
    private float y;
    private float speed;
    
    public ChangingVehicle(float x, float y, float speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }
    
    public ChangingVehicle(){

    }
    
    public float getX() {
        return x;
    }
    public void setX(float x) {
        this.x = x;
    }
    public float getY() {
        return y;
    }
    public void setY(float y) {
        this.y = y;
    }
    public float getSpeed() {
        return speed;
    }
    public void setSpeed(float speed) {
        this.speed = speed;
    }


}
