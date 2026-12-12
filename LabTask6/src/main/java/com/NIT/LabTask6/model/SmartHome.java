package com.NIT.LabTask6.model;

import com.NIT.LabTask6.validation.CollectionValidator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

public class SmartHome {

    private List<String> devices;
    private Vector<String> supportedModes;
    private Set<String> rooms;
    private Map<String, String> deviceLocations;

    public List<String> getDevices() {
        return devices;
    }

    public void setDevices(List<String> devices) {
        this.devices = CollectionValidator.requireNonEmptyList(devices, "devices");
    }

    public Vector<String> getSupportedModes() {
        return supportedModes;
    }

    public void setSupportedModes(Vector<String> supportedModes) {
        this.supportedModes = CollectionValidator.requireNonEmptyVector(supportedModes, "supportedModes");
    }

    public Set<String> getRooms() {
        return rooms;
    }

    public void setRooms(Set<String> rooms) {
        this.rooms = CollectionValidator.requireNonEmptySet(rooms, "rooms");
    }

    public Map<String, String> getDeviceLocations() {
        return deviceLocations;
    }

    public void setDeviceLocations(Map<String, String> deviceLocations) {
        this.deviceLocations = CollectionValidator.requireNonEmptyMap(deviceLocations, "deviceLocations");
    }

    @Override
    public String toString() {
        return "SmartHome [devices=" + devices + ", supportedModes=" + supportedModes
                + ", rooms=" + rooms + ", deviceLocations=" + deviceLocations + "]";
    }
}
