package com.topics.adapter.philips;

public class PhilipsAPI { // Adaptee class in Adapter pattern

    // Light
    public String powerOnDevice() {// represent adaptee class in adapter pattern
        return "Philips Light: Power ON";
    }

    public String powerOffDevice() {
        return "Philips Light: Power OFF";
    }

    public String adjustLightIntensity(int level) {
        return "Philips Light: Brightness changed to " + level + "%";
    }

    // Thermostat
    public String enableHeating() {
        return "Philips Thermostat turned ON";
    }

    public String disableHeating() {
        return "Philips Thermostat turned OFF";
    }

    public String setTargetTemperature(int temperature) {
        return "Philips Thermostat: Temperature set to " + temperature + "°C";
    }

    // Door Lock
    public String secureDoor() {
        return "Philips Door LOCKED";
    }

    public String releaseDoor() {
        return "Philips Door UNLOCKED";
    }
}