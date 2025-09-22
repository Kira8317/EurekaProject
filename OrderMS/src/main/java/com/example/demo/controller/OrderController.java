package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.repo.Order;
import com.example.demo.repo.OrderRepository;
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired	
	OrderRepository orderrepository;
	
	@PostMapping	
	public void postorder(Order ord) {
		orderrepository.save(ord);
	}
	@GetMapping
	public List<Order> getorder() {
		 return orderrepository.findAll();
	}
		
		
	}


