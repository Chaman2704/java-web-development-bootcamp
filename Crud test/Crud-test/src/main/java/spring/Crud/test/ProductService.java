package spring.Crud.test;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	 
	@Autowired
	ProductRepo repo;
	
	public List<Product> display(){
		return repo.findAll();
	}
	
	public Product insertData(Product P) {
		
		 return repo.save(P);
				 
	}
	

	
}
