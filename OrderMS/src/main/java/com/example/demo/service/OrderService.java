package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repo.Order;
import com.example.demo.repo.OrderRepository;
@Service
public class OrderService {
	@Autowired
	private OrderRepository orderRepository;
	
	public Order addOrder(Order ord){
		return orderRepository.save(ord);
		
	}
	public void delete(Long id){
		 orderRepository.deleteById(id);
	}	
}

