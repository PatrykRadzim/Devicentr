package com.devicentr.model.device;

import com.devicentr.model.category.Category;
import com.devicentr.model.expense.Expense;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false, unique = true)
    private String name;

    private LocalDate purchaseDate;
    private BigDecimal price;

    @OneToMany(mappedBy = "device")
    private List<Expense> expenses;
}
