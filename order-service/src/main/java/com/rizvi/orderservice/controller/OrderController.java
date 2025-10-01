package com.rizvi.orderservice.controller;


import com.rizvi.orderservice.dto.OrderDTO;
import com.rizvi.orderservice.dto.OrderDTOFromFE;
import com.rizvi.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@Valid @RequestBody OrderDTOFromFE orderDetails){

        logger.info("Received order details with userId: {}", orderDetails.getUserId());
        OrderDTO orderSavedInDB = orderService.saveOrderInDb(orderDetails);
        return new ResponseEntity<>(orderSavedInDB, HttpStatus.CREATED);
    }

//    @GetMapping("/getOrder/{orderId}")
//    public ResponseEntity<OrderDTO> getOrder(@PathVariable String orderId) {
//        return ResponseEntity.ok(orderService.getOrder(orderId));
//    }
//
//    @GetMapping("/getAllOrders")
//    public ResponseEntity<List<OrderDTO>> getAllOrders() {
//        return ResponseEntity.ok(orderService.getAllOrders());
//    }


}
