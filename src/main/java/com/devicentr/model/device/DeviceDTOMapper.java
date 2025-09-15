package com.devicentr.model.device;

import com.devicentr.model.category.Category;
import com.devicentr.model.category.CategoryDTO;
import com.devicentr.service.CategoryService;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
@AllArgsConstructor
public class DeviceDTOMapper {

    private CategoryService categoryService;

    public DeviceDTO toDTO(Device device) {
        return new DeviceDTO(device.getCategory().getName(), device.getName(), device.getPurchaseDate(), device.getPrice());
    }

    public Device toEntity(DeviceDTO deviceDTO) {
        // If the category exists, the code assigns it to the device.
        // If not, creates a new category with given name.
        Category category;
        try {
            category = categoryService.findByName(deviceDTO.category());
        } catch (ResponseStatusException e) {
            category = categoryService.save(new CategoryDTO(deviceDTO.category()));
        }

        Device device = new Device();
        device.setCategory(category);
        device.setName(deviceDTO.name());
        device.setPurchaseDate(deviceDTO.purchaseDate());
        device.setPrice(deviceDTO.price());

        return device;
    }
}
