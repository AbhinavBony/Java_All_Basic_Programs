package org.SOLID_PRINCIPLE;
interface Bike{
    void turnOnEngine();
    void accelerate();
}
class MotorCycle implements Bike{
    boolean isEngineOn;
    int speed;
    @Override
    public void turnOnEngine() {
        isEngineOn = true;
    }

    @Override
    public void accelerate() {
        speed = speed + 10;
    }
}
class Bicycle implements Bike{
    @Override
    public void turnOnEngine() {
        throw new AssertionError("does not have engine!!!");
    }
    @Override
    public void accelerate() {
        // do something with acceleration.
    }
}
public class Liskovs_Substitution_Principle {
    public static void main(String[] args) {

    }
}
