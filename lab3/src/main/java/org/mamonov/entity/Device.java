package org.mamonov.entity;

import java.util.Objects;

public class Device {
    private Integer id;
    private String model;
    private Integer batteryLevel;

    public Device() {
    }

    public Device(String model, Integer batteryLevel) {
        this.model = model;
        this.batteryLevel = batteryLevel;
    }

    public Device(Integer id, String model, Integer batteryLevel) {
        this.id = id;
        this.model = model;
        this.batteryLevel = batteryLevel;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(Integer batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Device device)) return false;
        return Objects.equals(id, device.id)
                && Objects.equals(model, device.model)
                && Objects.equals(batteryLevel, device.batteryLevel);
    }
    
    public int hashCode() {
        return Objects.hash(id, model, batteryLevel);
    }

    public String toString() {
        return "Device{id=" + id + ", model='" + model + "', batteryLevel=" + batteryLevel + "}";
    }
}