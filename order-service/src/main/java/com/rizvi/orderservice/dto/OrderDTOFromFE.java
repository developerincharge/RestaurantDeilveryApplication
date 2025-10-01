package com.rizvi.orderservice.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTOFromFE {
    private List<FoodItemsDTO> foodItemsList;
    @Min(value = 1, message = "UserId must be greater than 0")
    private Integer userId;
    private Restaurant restaurant;

}
