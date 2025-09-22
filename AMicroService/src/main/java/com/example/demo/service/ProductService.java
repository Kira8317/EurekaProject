package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repo.Product;
import com.example.demo.repo.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	public Optional<Product> getProductbyId(Long id){
		return productRepository.findById(id);
	}
	
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}
	
	public Product addProduct(Product prod) {
		return productRepository.save(prod);
	}
	
	
	  public List<Product> getProductsByPricelessThan(Double price) { return
	  productRepository.filterByPrice(price); }
	  
	  public List<Product> getProductsByName(String name) { return
	  productRepository.filterByName(name); }
	 


}