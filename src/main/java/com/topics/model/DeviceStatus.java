package com.topics.model;

public class DeviceStatus {

    private String deviceName;
    private String state;
    private String statusMessage;


    public DeviceStatus(
            String deviceName,
            String state,
            String statusMessage) {
        this.deviceName = deviceName;
        this.state = state;
        this.statusMessage = statusMessage;
        
    }
    

    public String getDeviceName() {
        return deviceName;
    }

    public String isState() {
        return state;
    }

    public String getStatusMessage() {
        return statusMessage;
    }



    @Override
    public String toString() {
        return "Device: " + deviceName +
               "\nState: " + state +
               "\nStatus: " + statusMessage + '\n';
    }


    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }


    public void setState(String state) {
        this.state = state;
    }


    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }
}