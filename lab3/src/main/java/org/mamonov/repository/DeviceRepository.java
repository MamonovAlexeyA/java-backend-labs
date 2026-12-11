package org.mamonov.repository;

import org.mamonov.entity.Device;

import java.util.List;
import java.util.Optional;

public interface DeviceRepository {

    void createTableIfNotExists();

    int save(Device device);

    Optional<Device> findById(int id);

    Optional<Device> findByModel(String model);

    List<Device> findAll();

    boolean update(Device device);

    void deleteById(int id);
}