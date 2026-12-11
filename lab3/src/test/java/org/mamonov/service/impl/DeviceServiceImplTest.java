package org.mamonov.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mamonov.entity.Device;
import org.mamonov.exception.DeviceNotFoundException;
import org.mamonov.repository.DeviceRepository;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeviceServiceImplTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeviceServiceImpl deviceService;

    @Test
    void save_shouldReturnGeneratedId_whenDataIsValid() {
        when(deviceRepository.save(new Device("iPhone 15", 85))).thenReturn(1);

        int id = deviceService.save("iPhone 15", 85);

        assertEquals(1, id);
        verify(deviceRepository).save(new Device("iPhone 15", 85));
    }

    @Test
    void save_shouldThrowException_whenModelIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> deviceService.save("   ", 50));
        verify(deviceRepository, never()).save(any());
    }

    @Test
    void save_shouldThrowException_whenBatteryLevelOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> deviceService.save("iPhone 15", 150));
        assertThrows(IllegalArgumentException.class, () -> deviceService.save("iPhone 15", -5));
        verify(deviceRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnDevice_whenExists() {
        Device expected = new Device(1, "iPhone 15", 85);
        when(deviceRepository.findById(1)).thenReturn(Optional.of(expected));

        Device actual = deviceService.findById(1);

        assertEquals(expected, actual);
    }

    @Test
    void findById_shouldThrowNotFound_whenDoesNotExist() {
        when(deviceRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(DeviceNotFoundException.class, () -> deviceService.findById(99));
    }

    @Test
    void findByModel_shouldReturnDevice_whenExists() {
        Device expected = new Device(2, "iPad Air", 50);
        when(deviceRepository.findByModel("iPad Air")).thenReturn(Optional.of(expected));

        Device actual = deviceService.findByModel("iPad Air");

        assertEquals(expected, actual);
    }

    @Test
    void findByModel_shouldThrowNotFound_whenDoesNotExist() {
        when(deviceRepository.findByModel("Nokia")).thenReturn(Optional.empty());

        assertThrows(DeviceNotFoundException.class, () -> deviceService.findByModel("Nokia"));
    }

    @Test
    void findByModel_shouldThrowException_whenModelIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> deviceService.findByModel(""));
        verify(deviceRepository, never()).findByModel(any());
    }

    @Test
    void findAll_shouldReturnListOfDevices() {
        List<Device> expected = List.of(
                new Device(1, "iPhone 15", 85),
                new Device(2, "iPad Air", 50)
        );
        when(deviceRepository.findAll()).thenReturn(expected);

        List<Device> actual = deviceService.findAll();

        assertEquals(2, actual.size());
        assertEquals(expected, actual);
    }

    @Test
    void findAll_shouldReturnEmptyList_whenNoDevices() {
        when(deviceRepository.findAll()).thenReturn(List.of());

        List<Device> actual = deviceService.findAll();

        assertTrue(actual.isEmpty());
    }

    @Test
    void update_shouldSucceed_whenDeviceExists() {
        Device device = new Device(1, "iPhone 15 Pro", 100);
        when(deviceRepository.update(device)).thenReturn(true);

        assertDoesNotThrow(() -> deviceService.update(device));
        verify(deviceRepository).update(device);
    }

    @Test
    void update_shouldThrowNotFound_whenDeviceDoesNotExist() {
        Device device = new Device(99, "iPhone 15 Pro", 100);
        when(deviceRepository.update(device)).thenReturn(false);

        assertThrows(DeviceNotFoundException.class, () -> deviceService.update(device));
    }

    @Test
    void update_shouldThrowException_whenIdIsNull() {
        Device device = new Device("iPhone 15 Pro", 100);

        assertThrows(IllegalArgumentException.class, () -> deviceService.update(device));
        verify(deviceRepository, never()).update(any());
    }

    @Test
    void deleteById_shouldCallRepository() {
        deviceService.deleteById(1);

        verify(deviceRepository).deleteById(1);
    }
}