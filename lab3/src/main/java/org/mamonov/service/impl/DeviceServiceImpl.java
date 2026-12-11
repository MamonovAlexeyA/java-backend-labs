package org.mamonov.service.impl;

import org.mamonov.entity.Device;
import org.mamonov.exception.DeviceNotFoundException;
import org.mamonov.repository.DeviceRepository;
import org.mamonov.service.DeviceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public int save(String model, int batteryLevel) {
        validateFields(model, batteryLevel);
        Device device = new Device(model.trim(), batteryLevel);
        return deviceRepository.save(device);
    }

    public Device findById(int id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Устройство с id=" + id + " не найдено"));
    }

    public Device findByModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Модель устройства не может быть пустой");
        }
        return deviceRepository.findByModel(model.trim())
                .orElseThrow(() -> new DeviceNotFoundException("Устройство с моделью '" + model + "' не найдено"));
    }

    public List<Device> findAll() {
        return deviceRepository.findAll();
    }

    public void update(Device device) {
        if (device == null || device.getId() == null) {
            throw new IllegalArgumentException("Устройство и его id не могут быть null");
        }
        validateFields(device.getModel(), device.getBatteryLevel());

        boolean updated = deviceRepository.update(device);
        if (!updated) {
            throw new DeviceNotFoundException("Устройство с id=" + device.getId() + " не найдено");
        }
    }

    public void deleteById(int id) {
        deviceRepository.deleteById(id);
    }

    private void validateFields(String model, Integer batteryLevel) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Модель устройства не может быть пустой");
        }
        if (batteryLevel == null || batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Уровень заряда должен быть в диапазоне от 0 до 100");
        }
    }
}