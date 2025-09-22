package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ProductController {
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/product/order-info")
	public String getOrderInfo() {
		String orderServiceUrl="http://OrderMs/order";
		return restTemplate.getForObject(orderServiceUrl,String.class);
	}

}
