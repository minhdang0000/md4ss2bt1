package com.example.api.service;

import com.example.api.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public String checkHealth(){
        return "Order Service is Up";
    }
}
