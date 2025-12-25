package com.jsp.spring.layers.service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.jsp.spring.layers.entity.Product;
import com.jsp.spring.layers.repository.ProductRepository;

@Component
public class ProductService {

	@Autowired
	private ProductRepository  productrespository;
	
	Scanner sc = new Scanner(System.in);

	
	public void addProduct() {
		Product product = new Product();
		System.out.println("Enter title: ");
		product.setTitle(sc.next());
		System.out.println("Enter Brand: ");
		product.setBrand(sc.next());
		System.out.println("Enter Price: ");
		product.setPrice(sc.nextInt());
		
		productrespository.saveProduct(product);
		
//		Generating response
		System.out.println("Product object successfully");
	}

	public void findAllProduct() {
	List<Product> products =productrespository.findAll();	
	
//	Generating response
	if(products.isEmpty()) {
		System.out.println("No Product object found");
	}
	else {
		for(Product product : products) {
			System.out.println(product);
		}
	}
	}
	
	public void findProductId() {
		System.out.println("Enter the Id to find: ");
		int id = sc.nextInt();
		
		Product product = productrespository.findProductId(id);
		if(product != null)
			System.out.println(product);
		else
			System.out.println("Not found");
		
	}
	
	public void updateProductPriceById() {
		System.out.println("Enter the id to update: ");
		int id = sc.nextInt();
		System.out.println("Enter new Price: ");
		int newPrice = sc.nextInt();
		sc.nextLine();
		
		Product products = productrespository.findProductId(id);
		if(products != null) {
			products.setPrice(newPrice);
			productrespository.updateProductPriceById(products);
			System.out.println(products);
			System.out.println("Updated successfully");
		}else {
			System.out.println(id+"cannot found");
		}
	}
	
	public void deleteProductById() {
		System.out.println("Enter the Id to delete: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		Product products = productrespository.findProductId(id);
		if(products != null) {
			productrespository.deletById(id);
			System.out.println("Deleted successfully");
		}
		else {
			System.out.println(id+"cannot found");
		}
	}
}
