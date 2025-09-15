package com.devicentr.model.expense;

import com.devicentr.service.DeviceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ExpenseDTOMapper {

    private DeviceService deviceService;

    public ExpenseDTO toDTO(Expense expense) {
        return new ExpenseDTO(expense.getDevice().getName(), expense.getType().name(), expense.getTitle(), expense.getDescription(), expense.getDate(), expense.getCost());
    }

    public Expense toEntity(ExpenseDTO expenseDTO) {
        Expense expense = new Expense();

        expense.setDevice(deviceService.findByName(expenseDTO.device()));

        if (expenseDTO.type() != null) {
            try {
                expense.setType(ExpenseType.valueOf(expenseDTO.type().trim().toUpperCase()));
            } catch (IllegalArgumentException e) {
                expense.setType(ExpenseType.OTHER);
            }
        } else {
            expense.setType(ExpenseType.OTHER);
        }

        expense.setTitle(expenseDTO.title());
        expense.setDescription(expenseDTO.description());
        expense.setDate(expenseDTO.date());
        expense.setCost(expenseDTO.cost());

        return expense;
    }
}
