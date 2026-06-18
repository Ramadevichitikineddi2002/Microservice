package com.example.order.controller;

import com.example.order.dto.OrderDto;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @GetMapping("/allOrders")
    public List<OrderDto> getAllOrders()
    {
        return orderService.getAllUserOrders();
    }
    @GetMapping("id/{id}")
    public ResponseEntity<?> getById(@PathVariable int id)
    {
        OrderDto orderDto=orderService.getUserById(id);
        return ResponseEntity.ok(orderDto);
    }

}
