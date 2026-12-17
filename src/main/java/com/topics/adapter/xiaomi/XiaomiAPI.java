package com.topics.adapter.xiaomi;

public class XiaomiAPI {// represent adaptee class in adapter pattern
    public String powerOnDevice() {
        return("Xiaomi Light: Power ON");
    }

    public String powerOffDevice() {
        return("Xiaomi Light: Power OFF");
    }

    public String adjustLightIntensity(int level) {
        return("Xiaomi Light: Brightness changed to " + level + "%");
    }

     // Thermostat
    public String enableHeating() {
        return "Xiaomi Thermostat turned ON";
    }

    public String disableHeating() {
        return "Xiaomi Thermostat turned OFF";
    }

    public String setTargetTemperature(int temperature) {
        return "Temperature set to " + temperature + "°C";
    }

    // Door Lock
    public String secureDoor() {
        return "Xiaomi Door LOCKED";
    }

    public String releaseDoor() {
        return "Xiaomi Door UNLOCKED";
    }

}
