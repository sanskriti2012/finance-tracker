package com.sanskriti.finance_tracker.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String description;
    private Double amount;
    
    @Enumerated(EnumType.STRING)
    private Type type;
    
    private String category;
    private LocalDate date = LocalDate.now();
    
    public enum Type {
        INCOME, EXPENSE
    }
}
