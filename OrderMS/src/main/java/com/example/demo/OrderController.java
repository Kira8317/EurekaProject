package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/order/prouct-info")
	public String getProductInfo() {
		String productServiceUrl="http://AMicroService/products";
		return restTemplate.getForObject(productServiceUrl, String.class);
	}
	

}
