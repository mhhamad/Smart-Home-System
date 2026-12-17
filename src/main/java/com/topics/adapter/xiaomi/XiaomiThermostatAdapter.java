package com.topics.adapter.xiaomi;

import com.topics.adapter.VendorAPI;
import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public class XiaomiThermostatAdapter extends VendorAPI {// represent adapter class in adapter pattern

    private XiaomiAPI xiaomiAPI;
    String State = "OFF";

    public XiaomiThermostatAdapter() {
        this.xiaomiAPI = new XiaomiAPI();
    }

    @Override
    public DeviceStatus executeCommand(DeviceCommand command) {

        String statusMessage = "";

        switch (command.getCommand()) {

            case "ON":
                statusMessage = xiaomiAPI.enableHeating();
                State = "ON";
                break;

            case "OFF":
                statusMessage = xiaomiAPI.disableHeating();
                State = "OFF";
                break;

            case "SET_TEMPERATURE":
                statusMessage = xiaomiAPI.setTargetTemperature(command.getValue());
                break;

            default:
                throw new UnsupportedOperationException(
                    "Command not supported: " + command.getCommand()
                );
        }

        return new DeviceStatus("Xiaomi Thermostat", State, statusMessage);
    }
}