package com.devicentr.service;

import com.devicentr.model.device.Device;
import com.devicentr.model.device.DeviceDTO;
import com.devicentr.model.device.DeviceDTOMapper;
import com.devicentr.repository.DeviceRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class DeviceService {

    private DeviceRepository repository;
    private DeviceDTOMapper mapper;

    public Device save(DeviceDTO deviceDTO) {
        Device device = mapper.toEntity(deviceDTO);
        return repository.save(device);
    }

    public List<Device> findAll() {
        return repository.findAll();
    }

    public Device findByName(String name) {
        return repository.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Device '" + name + "' not found"));
    }
}
