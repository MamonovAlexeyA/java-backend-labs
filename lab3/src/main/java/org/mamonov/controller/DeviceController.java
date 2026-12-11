package org.mamonov.controller;

import org.mamonov.entity.Device;
import org.mamonov.service.DeviceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int save(@RequestBody Device device) {
        if (device.getBatteryLevel() == null) {
            throw new IllegalArgumentException("Уровень заряда не указан");
        }
        return deviceService.save(device.getModel(), device.getBatteryLevel());
    }

    @GetMapping("/{id}")
    public Device findById(@PathVariable("id") int id) {
        return deviceService.findById(id);
    }

    @GetMapping("/by-model")
    public Device findByModel(@RequestParam("model") String model) {
        return deviceService.findByModel(model);
    }

    @GetMapping
    public List<Device> findAll() {
        return deviceService.findAll();
    }

    @PutMapping("/{id}")
    public void update(@PathVariable("id") int id, @RequestBody Device device) {
        device.setId(id);
        deviceService.update(device);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable("id") int id) {
        deviceService.deleteById(id);
    }
}