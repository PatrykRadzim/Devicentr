package com.devicentr.controller;

import com.devicentr.model.category.CategoryDTO;
import com.devicentr.model.category.CategoryDTOMapper;
import com.devicentr.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService service;
    private CategoryDTOMapper mapper;

    @PostMapping("")
    public CategoryDTO post(@RequestBody CategoryDTO categoryDTO) {
        return mapper.toDTO(service.save(categoryDTO));
    }

    @GetMapping("")
    public List<CategoryDTO> getAll() {
        return service.findAll().stream()
                .map(mapper::toDTO)
                .toList();
    }
}
