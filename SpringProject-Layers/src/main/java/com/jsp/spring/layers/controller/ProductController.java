package com.jsp.spring.layers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.jsp.spring.layers.service.ProductService;

@Component
public class ProductController {
	@Autowired
	private ProductService productService;
	
	public void addProduct() {
		productService.addProduct();
	}
	public void findProductId() {
		productService.findProductId();
	}
	public void findAllProduct() {
		productService.findAllProduct();
	}
	
	public void updateProductPriceById() {
		productService.updateProductPriceById();
	}
	public void deleteProductById() {
		productService.deleteProductById();
	}
	
	
}
