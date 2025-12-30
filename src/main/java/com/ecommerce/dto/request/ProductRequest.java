package com.ecommerce.dto.request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
// i made this change from Git
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotBlank(message = "Product name is required") // @Valid trigger these validations, these are not db validations
    private String name;

    @Size(max = 500,message = "Description can be max 500 characters")
    private String description;

    @NotNull(message = "Price cannot be null")
    @Min(value = 0,message = " Price must be greater than 0")
    private BigDecimal price;

    @Min(value = 0,message = " stock cannot be negative")
    private Integer stock;

    public String getName() {
        return name;
    }
}
