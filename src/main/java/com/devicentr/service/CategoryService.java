package com.devicentr.service;

import com.devicentr.model.category.Category;
import com.devicentr.model.category.CategoryDTO;
import com.devicentr.model.category.CategoryDTOMapper;
import com.devicentr.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {

    private CategoryRepository repository;
    private CategoryDTOMapper mapper;

    public Category save(CategoryDTO categoryDTO) {
        Category category = mapper.toEntity(categoryDTO);

        return repository.save(category);
    }

    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category findByName(String name) {
        return repository.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category '" + name + "' not found"));
    }
}
