import mixed.good_practice.Switchable;
import mixed.good_practice.Thermostat;

public class HomeAutomation {
    public void turnOnDevice(Switchable device){
        device.turnOn();
    }
    public void setDeviceTemperature(Thermostat device, int temp){
        device.adjustTemperature(temp);
    }
}

class AirConditioner implements  Switchable, Thermostat {
    public void turnOn() { System.out.println("AC On"); }
    public void adjustTemperature(int t) { System.out.println("Temp set to " + t); }
}

class Light implements Switchable {
    public void turnOn() { System.out.println("Light On"); }
}