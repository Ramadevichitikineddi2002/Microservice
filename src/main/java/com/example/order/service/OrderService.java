package com.example.order.service;

import com.example.order.dto.OrderDto;
import com.example.order.entity.Order;
import com.example.order.exception.UserNotFoundException;
import com.example.order.respository.OrderRespository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@org.springframework.stereotype.Service
public class OrderService {
    @Autowired
    private OrderRespository repo;
    public List<OrderDto> getAllUserOrders()
    {
        List<Order> orders=repo.findAll();
        List<OrderDto> dtolist=new ArrayList<>();
        for(Order order: orders)
        {
            OrderDto dto=new OrderDto();
            dto.setOrderId(order.getOrderId());
            dto.setProductId(order.getProductId());
            dtolist.add(dto);

        }
        return dtolist;

    }
    public OrderDto getUserById(int id)
    {
        Order order=repo.findById(id).orElseThrow(() -> new UserNotFoundException("User not Found"));
        OrderDto dto=new OrderDto();
        dto.setOrderId(order.getOrderId());
        dto.setProductId(order.getProductId());
        return dto;
    }

}
