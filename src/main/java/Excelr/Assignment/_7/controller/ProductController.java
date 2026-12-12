package Excelr.Assignment._7.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import Excelr.Assignment._7.controller.service.ProductService;
import Excelr.Assignment._7.model.Product;

@RestController
public class ProductController {
	//post api
//	GET /api/products: Fetch all products.
//	• POST /api/products: Add a new product.
//	• PUT /api/products/{id}: Update a product by ID.
//	• DELETE /api/products/{id}: Delete a product by ID.

	
	@Autowired
	private ProductService productService;
	
	@PostMapping("/api/products")
	public String addProduct(@RequestBody Product product) {
		productService.addpd(product);
		
		return "Created SucceSfully";		
		
	}
	//get api
	@GetMapping("/api/products")
	public List<Product> getProducts() {
		return productService.getAllpdList();
		
				
		
	}
	//delete api
	@DeleteMapping("/api/products/{id}")
	public String DeleteProduct(@PathVariable int id) {
		return productService.deleteProductWithId(id);
		
				
		
	}
	//update upi
	@PutMapping("/api/products/{id}")
	public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
		return productService.updateProductWithId(id,product);
		
				
		
	}

}
