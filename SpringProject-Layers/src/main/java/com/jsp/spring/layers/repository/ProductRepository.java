package com.jsp.spring.layers.repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.jsp.spring.layers.entity.Product;

@Component
public class ProductRepository {

	@Autowired
	private EntityManagerFactory emf;
	
	public void saveProduct(Product product) {
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(product);
		et.commit();
		em.close();
	}
	public List<Product> findAll(){
		EntityManager em = emf.createEntityManager();
		Query query = em.createQuery("FROM Product");
		List<Product> products = query.getResultList();
		em.close();
		return products;

	}


	public void updateProductById(Product product) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.merge(product);
		et.commit();
		em.close();
	}
	
	public void updateProductPriceById(Product products) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.merge(products);
		et.commit();
		em.close();
		
	}

	public void deletById(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Product products = em.find(Product.class,id);
		em.remove(products);
		et.commit();
		em.close();
		
	}

	public List<Product> findAllProduct(Product product) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(product);
		et.commit();
		return null;
	}
	public Product findProductId(int id) {
		EntityManager em = emf.createEntityManager();
		Product products = em.find(Product.class, id);
		em.close();
		return products;
	}	

}
