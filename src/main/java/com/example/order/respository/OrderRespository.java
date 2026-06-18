package com.example.order.respository;

import com.example.order.dto.OrderDto;
import com.example.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRespository extends JpaRepository<Order,Integer> {



}
