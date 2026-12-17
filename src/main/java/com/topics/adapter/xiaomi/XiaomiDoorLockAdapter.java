package com.topics.adapter.xiaomi;

import com.topics.adapter.VendorAPI;
import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public class XiaomiDoorLockAdapter extends VendorAPI {// represent adapter class in adapter pattern

    private XiaomiAPI xiaomiAPI;
    String State = "UNLOCKED";

    public XiaomiDoorLockAdapter() {
        this.xiaomiAPI = new XiaomiAPI();
    }

    @Override
    public DeviceStatus executeCommand(DeviceCommand command) {

        String statusMessage = "";

        switch (command.getCommand()) {

            case "LOCK":
                statusMessage = xiaomiAPI.secureDoor();
                State = "LOCKED";
                break;

            case "UNLOCK":
                statusMessage = xiaomiAPI.releaseDoor();
                State = "UNLOCKED";
                break;

            default:
                throw new UnsupportedOperationException(
                    "Command not supported: " + command.getCommand()
                );
        }

        return new DeviceStatus("Xiaomi Door Lock", State, statusMessage);
    }
}
