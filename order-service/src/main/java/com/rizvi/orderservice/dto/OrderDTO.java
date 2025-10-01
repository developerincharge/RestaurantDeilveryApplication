package com.rizvi.orderservice.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private List<FoodItemsDTO> foodItems; // Matches foodItemsList from Order
    private Integer userId;              // Should come from userDTO.id
    private Restaurant restaurant;

}
