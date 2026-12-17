package com.topics.adapter;

import com.topics.model.DeviceCommand;
import com.topics.model.DeviceStatus;

public abstract class VendorAPI {// represent target class in adapter pattern
    public abstract DeviceStatus executeCommand(DeviceCommand command);
}
