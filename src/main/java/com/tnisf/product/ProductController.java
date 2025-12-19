package com.tnisf.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	//Retrieval
	@GetMapping("/product")
	public List<Product> list(){
		return service.listAll();
	}
	
//Retrieve By Id
	@GetMapping("/product/{id}")
	public ResponseEntity <Product> get(@PathVariable Integer id){
		try {
			Product product = service.get(id);
			return new ResponseEntity<Product> (HttpStatus.OK);
			
		}
		catch(Exception e) {
			//TODO Auto-generated catch block
			return new ResponseEntity<Product>(HttpStatus.NOT_FOUND);
		}
	}
	//create
	@PostMapping("/product")
	public Product add(@RequestBody  Product product) {
		return 
				service.save(product);
	}
	//Update
	@PutMapping("/product/{id}")
	public Product update(@RequestBody Product product,@PathVariable Integer id){
		product.setId(id);
		return service.save(product);
		
}
	@DeleteMapping("/product/{id}")
	public void delete(@PathVariable Integer id){
		service.delete(id);
	}
}
