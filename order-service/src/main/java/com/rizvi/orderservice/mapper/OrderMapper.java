package com.rizvi.orderservice.mapper;

import com.rizvi.orderservice.dto.OrderDTO;
import com.rizvi.orderservice.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;


@Mapper
public interface OrderMapper {

    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
    Order mapOrderDTOToOrder(OrderDTO orderDTO);

    @Mapping(source = "foodItemsList", target = "foodItems")
    @Mapping(source = "userDTO.id", target = "userId")
    OrderDTO mapOrderToOrderDTO(Order order);

}
