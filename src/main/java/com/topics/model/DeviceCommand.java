package com.topics.model;

public class DeviceCommand {
    String command;//like ON, OFF, SET_BRIGHTNESS, SET_TEMPERATURE, LOCK, UNLOCK.
    int value;// optional value for commands like SET_BRIGHTNESS, SET_TEMPERATURE, etc.

    
    public DeviceCommand(String command) {
        this.command = command;
        this.value = 0;
    }
    public DeviceCommand(String command,int value) {
        this.command = command;
        this.value = value;
    }
    public String getCommand() {
        return command;
    }
    public int getValue() {
        return value;
    }

    
}
