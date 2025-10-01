package com.rizvi.decode.foodcatalogue.mapper;


import com.rizvi.decode.foodcatalogue.dto.FoodItemDTO;
import com.rizvi.decode.foodcatalogue.entity.FoodItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FoodItemMapper {

    FoodItemMapper INSTANCE = Mappers.getMapper(FoodItemMapper.class);

    @Mapping(target = "quantity", defaultValue = "0")
    FoodItem mapFoodItemDTOToFoodItem(FoodItemDTO foodItemDTO);

    FoodItemDTO mapFoodItemToFoodItemDto(FoodItem foodItem);

}
