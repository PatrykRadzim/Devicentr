package com.devicentr.model.expense;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseDTO(String device, String type, String title, String description, LocalDate date,
                         BigDecimal cost) {

}
