package com.topics.adapter.philips;

import com.topics.adapter.VendorAPI;
import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public class PhilipsDoorLockAdapter extends VendorAPI {// represent adapter class in adapter pattern

    private PhilipsAPI philipsAPI;
    String State = "UNLOCKED";

    public PhilipsDoorLockAdapter() {
        this.philipsAPI = new PhilipsAPI();
    }

    @Override
    public DeviceStatus executeCommand(DeviceCommand command) {

        String statusMessage = "";

        switch (command.getCommand()) {

            case "LOCK":
                statusMessage = philipsAPI.secureDoor();
                State = "LOCKED";
                break;

            case "UNLOCK":
                statusMessage = philipsAPI.releaseDoor();
                State = "UNLOCKED";
                break;

            default:
                throw new UnsupportedOperationException(
                    "Command not supported: " + command.getCommand()
                );
        }

        return new DeviceStatus("Philips Door Lock", State, statusMessage);
    }
}