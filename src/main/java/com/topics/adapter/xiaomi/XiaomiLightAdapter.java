package com.topics.adapter.xiaomi;

import com.topics.adapter.VendorAPI;
import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public class XiaomiLightAdapter extends VendorAPI {// represent adapter class in adapter pattern
    private XiaomiAPI xiaomiAPI;
    String State = "OFF";

    public XiaomiLightAdapter() {
        this.xiaomiAPI = new XiaomiAPI();
    }

    @Override
    public DeviceStatus executeCommand(DeviceCommand command) {
        String statusMessage = "";
        switch (command.getCommand()) {
            case "ON":
                statusMessage = xiaomiAPI.powerOnDevice();
                State = "ON";
                break;
            case "OFF":
                statusMessage = xiaomiAPI.powerOffDevice();
                State = "OFF";
                break;
            case "SET_BRIGHTNESS":
                statusMessage = xiaomiAPI.adjustLightIntensity(command.getValue());
                break;
            default:
                throw new UnsupportedOperationException("Command not supported: " + command.getCommand());
        }

        return new DeviceStatus("Xiaomi Light", State, statusMessage);
    }
    
}
