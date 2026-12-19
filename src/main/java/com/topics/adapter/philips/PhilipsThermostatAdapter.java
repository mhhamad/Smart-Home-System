package com.topics.adapter.philips;

import com.topics.adapter.VendorAPI;
import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public class PhilipsThermostatAdapter extends VendorAPI {// represent adapter class in adapter pattern

    private PhilipsAPI philipsAPI;
    String State = "OFF";

    public PhilipsThermostatAdapter() {
        this.philipsAPI = new PhilipsAPI();
    }

    @Override
    public DeviceStatus executeCommand(DeviceCommand command) {

        String statusMessage = "";

        switch (command.getCommand()) {

            case "ON":
                statusMessage = philipsAPI.enableHeating();
                State = "ON";
                break;

            case "OFF":
                statusMessage = philipsAPI.disableHeating();
                State = "OFF";
                break;

            case "SET_TEMPERATURE":
                statusMessage = philipsAPI.setTargetTemperature(command.getValue());
                break;

            default:
                throw new UnsupportedOperationException(
                    "Command not supported: " + command.getCommand()
                );
        }

        return new DeviceStatus("Philips Thermostat", State, statusMessage);
    }
}