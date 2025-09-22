package com.example.demo.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repo.Product;
import com.example.demo.service.ProductService;
 
 
 
@RestController
@RequestMapping("/products")
 
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	
	@GetMapping
	public List<Product> getProducts()
	{
		return productService.getAllProducts();
	}
	
	@RequestMapping("{prodId}")
 
	public Optional<Product> getProductById(@PathVariable("prodId") long prodId)
	{
		return productService.getProductbyId(prodId);
	}
	
	@PostMapping
	public void addProduct(@RequestBody Product prod){
		productService.addProduct(prod);
	}
	@GetMapping("/filter")
 
	public List<Product> getProductsByPriceLessThan(@RequestParam("price") Double price)
	{
		return productService.getProductsByPricelessThan(price);
	}
	
	@GetMapping("/filtername")
 
	public List<Product> getProductsByName(@RequestParam("name") String name)
	{
		return productService.getProductsByName(name);
	}
	
 
}
 
 
 