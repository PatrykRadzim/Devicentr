package com.devicentr.controller;

import com.devicentr.model.expense.ExpenseDTO;
import com.devicentr.model.expense.ExpenseDTOMapper;
import com.devicentr.service.ExpenseService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@AllArgsConstructor
public class ExpenseController {

    private ExpenseService service;
    private ExpenseDTOMapper mapper;

    @PostMapping("")
    public ExpenseDTO post(@RequestBody ExpenseDTO expenseDTO) {
        return mapper.toDTO(service.save(expenseDTO));
    }

    @GetMapping("")
    public List<ExpenseDTO> getAll() {
        return service.findAll().stream()
                .map(mapper::toDTO)
                .toList();
    }
}
