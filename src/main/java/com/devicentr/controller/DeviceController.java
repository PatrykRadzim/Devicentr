package com.devicentr.controller;

import com.devicentr.model.device.DeviceDTO;
import com.devicentr.model.device.DeviceDTOMapper;
import com.devicentr.service.DeviceService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
@AllArgsConstructor
public class DeviceController {

    private DeviceService service;
    private DeviceDTOMapper mapper;

    @PostMapping("")
    public DeviceDTO post(@RequestBody DeviceDTO deviceDTO) {
        return mapper.toDTO(service.save(deviceDTO));
    }

    @GetMapping("")
    public List<DeviceDTO> getAll() {
        return service.findAll().stream()
                .map(mapper::toDTO)
                .toList();
    }
}
