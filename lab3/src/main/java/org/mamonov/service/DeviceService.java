package org.mamonov.service;

import org.mamonov.entity.Device;

import java.util.List;

public interface DeviceService {

    int save(String model, int batteryLevel);

    Device findById(int id);

    Device findByModel(String model);

    List<Device> findAll();

    void update(Device device);

    void deleteById(int id);
}