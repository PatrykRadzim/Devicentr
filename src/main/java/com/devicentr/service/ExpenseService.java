package com.devicentr.service;

import com.devicentr.model.expense.Expense;
import com.devicentr.model.expense.ExpenseDTO;
import com.devicentr.model.expense.ExpenseDTOMapper;
import com.devicentr.repository.ExpenseRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ExpenseService {

    private ExpenseRepository repository;
    private ExpenseDTOMapper mapper;

    public Expense save(ExpenseDTO expenseDTO) {
        Expense expense = mapper.toEntity(expenseDTO);

        return repository.save(expense);
    }

    public List<Expense> findAll() {
        return repository.findAll();
    }

}
