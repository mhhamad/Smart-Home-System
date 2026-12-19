package com.topics;

import com.topics.adapter.VendorAPI;
import com.topics.adapter.philips.PhilipsDoorLockAdapter;
import com.topics.adapter.philips.PhilipsLightAdapter;
import com.topics.adapter.philips.PhilipsThermostatAdapter;
import com.topics.adapter.xiaomi.XiaomiDoorLockAdapter;
import com.topics.adapter.xiaomi.XiaomiLightAdapter;
import com.topics.adapter.xiaomi.XiaomiThermostatAdapter;
import com.topics.model.*;

public class Client {
    public static void main(String[] args) {
        VendorAPI XiaomiLightAdapter = new XiaomiLightAdapter();
        System.out.println(XiaomiLightAdapter.executeCommand(new DeviceCommand("OFF")));
        System.out.println(XiaomiLightAdapter.executeCommand(new DeviceCommand("ON")));
        System.out.println(XiaomiLightAdapter.executeCommand(new DeviceCommand("SET_BRIGHTNESS", 80)));

        VendorAPI XiaomiThermostatAdapter = new XiaomiThermostatAdapter();
        System.out.println(XiaomiThermostatAdapter.executeCommand(new DeviceCommand("ON")));
        System.out.println(XiaomiThermostatAdapter.executeCommand(new DeviceCommand("OFF")));
        System.out.println(XiaomiThermostatAdapter.executeCommand(new DeviceCommand("SET_TEMPERATURE", 25)));

        VendorAPI XiaomiDoorLockAdapter = new XiaomiDoorLockAdapter();
        System.out.println(XiaomiDoorLockAdapter.executeCommand(new DeviceCommand("LOCK")));
        System.out.println(XiaomiDoorLockAdapter.executeCommand(new DeviceCommand("UNLOCK")));

        VendorAPI PhilipsLightAdapter = new PhilipsLightAdapter();
        System.out.println(PhilipsLightAdapter.executeCommand(new DeviceCommand("OFF")));
        System.out.println(PhilipsLightAdapter.executeCommand(new DeviceCommand("ON")));
        System.out.println(PhilipsLightAdapter.executeCommand(new DeviceCommand("SET_BRIGHTNESS", 80)));

        VendorAPI PhilipsThermostatAdapter = new PhilipsThermostatAdapter();
        System.out.println(PhilipsThermostatAdapter.executeCommand(new DeviceCommand("ON")));
        System.out.println(PhilipsThermostatAdapter.executeCommand(new DeviceCommand("OFF")));
        System.out.println(PhilipsThermostatAdapter.executeCommand(new DeviceCommand("SET_TEMPERATURE", 25)));

        VendorAPI PhilipsDoorLockAdapter = new PhilipsDoorLockAdapter();
        System.out.println(PhilipsDoorLockAdapter.executeCommand(new DeviceCommand("LOCK")));
        System.out.println(PhilipsDoorLockAdapter.executeCommand(new DeviceCommand("UNLOCK")));

    }
}
