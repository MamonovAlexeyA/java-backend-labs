package org.mamonov.controller;

import org.junit.jupiter.api.Test;
import org.mamonov.entity.Device;
import org.mamonov.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DeviceRepository deviceRepository;

    @Test
    void save_shouldReturn201AndId() throws Exception {
        when(deviceRepository.save(any(Device.class))).thenReturn(1);

        mockMvc.perform(post("/api/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "model": "iPhone 15",
                                  "batteryLevel": 85
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(content().string("1"));
    }

    @Test
    void save_shouldReturn400_whenBatteryLevelInvalid() throws Exception {
        mockMvc.perform(post("/api/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "model": "iPhone 15",
                                  "batteryLevel": 200
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void findById_shouldReturn200AndDevice() throws Exception {
        when(deviceRepository.findById(1)).thenReturn(Optional.of(new Device(1, "iPhone 15", 85)));

        mockMvc.perform(get("/api/devices/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.model").value("iPhone 15"))
                .andExpect(jsonPath("$.batteryLevel").value(85));
    }

    @Test
    void findById_shouldReturn404_whenNotFound() throws Exception {
        when(deviceRepository.findById(99)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/devices/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void findByModel_shouldReturn200AndDevice() throws Exception {
        when(deviceRepository.findByModel("iPad Air"))
                .thenReturn(Optional.of(new Device(2, "iPad Air", 50)));

        mockMvc.perform(get("/api/devices/by-model").param("model", "iPad Air"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.model").value("iPad Air"))
                .andExpect(jsonPath("$.batteryLevel").value(50));
    }

    @Test
    void findAll_shouldReturn200AndJsonArray() throws Exception {
        when(deviceRepository.findAll()).thenReturn(List.of(
                new Device(1, "iPhone 15", 85),
                new Device(2, "iPad Air", 50)
        ));

        mockMvc.perform(get("/api/devices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].model").value("iPhone 15"))
                .andExpect(jsonPath("$[1].model").value("iPad Air"));
    }

    @Test
    void update_shouldReturn200_whenExists() throws Exception {
        when(deviceRepository.update(any(Device.class))).thenReturn(true);

        mockMvc.perform(put("/api/devices/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "model": "iPhone 15 Pro",
                                  "batteryLevel": 100
                                }
                                """))
                .andExpect(status().isOk());
    }

    @Test
    void update_shouldReturn404_whenNotFound() throws Exception {
        when(deviceRepository.update(any(Device.class))).thenReturn(false);

        mockMvc.perform(put("/api/devices/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "model": "iPhone 15 Pro",
                                  "batteryLevel": 100
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteById_shouldReturn204() throws Exception {
        mockMvc.perform(delete("/api/devices/1"))
                .andExpect(status().isNoContent());

        verify(deviceRepository).deleteById(1);
    }
}