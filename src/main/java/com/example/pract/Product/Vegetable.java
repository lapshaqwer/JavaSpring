package com.example.pract.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
@Entity 
@Table (name = "vegetables")
public class Vegetable {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @NotNull
    private Long id;

    @Column (nullable = false)
    @NotBlank (message = "Имя не может быть пустым")
    private String productName;

    @Column (nullable = false)
    @Min(1) @Max(200)
    private int count;
}
