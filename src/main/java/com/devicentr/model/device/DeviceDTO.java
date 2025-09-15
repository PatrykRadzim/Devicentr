package com.devicentr.model.device;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DeviceDTO (String category, String name, LocalDate purchaseDate, BigDecimal price){
}
