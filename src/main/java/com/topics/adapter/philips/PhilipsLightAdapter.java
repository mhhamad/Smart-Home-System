package com.topics.adapter.philips;

import com.topics.adapter.VendorAPI;
import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public class PhilipsLightAdapter extends VendorAPI {// represent adapter class in adapter pattern

    private PhilipsAPI philipsAPI;
    String State = "OFF";

    public PhilipsLightAdapter() {
        this.philipsAPI = new PhilipsAPI();
    }

    @Override
    public DeviceStatus executeCommand(DeviceCommand command) {

        String statusMessage = "";

        switch (command.getCommand()) {

            case "ON":
                statusMessage = philipsAPI.powerOnDevice();
                State = "ON";
                break;

            case "OFF":
                statusMessage = philipsAPI.powerOffDevice();
                State = "OFF";
                break;

            case "SET_BRIGHTNESS":
                statusMessage = philipsAPI.adjustLightIntensity(command.getValue());
                break;

            default:
                throw new UnsupportedOperationException(
                    "Command not supported: " + command.getCommand()
                );
        }

        return new DeviceStatus("Philips Light", State, statusMessage);
    }
}