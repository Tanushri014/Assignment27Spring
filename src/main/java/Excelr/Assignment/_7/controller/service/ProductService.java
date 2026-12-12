package Excelr.Assignment._7.controller.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import Excelr.Assignment._7.model.Product;

@Service
public class ProductService {

	
	
	
	
	List <Product> pdlst=new ArrayList<>();
	
	public List<Product> getAllpdList() {
		
		return pdlst;
		
	}

	public void addpd(Product product) {
		pdlst.add(product);
		
	}

	public String deleteProductWithId(int id) {
		boolean result=pdlst.removeIf(p->p.getId()==id);//but this will  conside as index and not product id ,son we need to check that first 
		//or we need to run a loop and check for pdlst(i).id=id
		 if (result) {
		        return "Product with ID " + id + " deleted successfully";
		    }
		return "Product with "+id+"deleted";
	}

	public Product updateProductWithId(int id,Product updatedProduct) {
		
		for(Product p:pdlst) {
			if(p.getId()==id) {
				p.setName(updatedProduct.getName());
				p.setPrice(updatedProduct.getPrice());
	            p.setQuantity(updatedProduct.getQuantity());

	            return p;
			}
		}
			
		//fetch existing product 
		//use getter and setter 
		return null;
	}

}
