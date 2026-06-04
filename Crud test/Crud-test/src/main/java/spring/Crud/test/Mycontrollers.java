package spring.Crud.test;

import java.security.Provider.Service;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping ("/api")
public class Mycontrollers {
	
	
	@Autowired 
	ProductService service;
	
	@RequestMapping ("/show")
	public String displaydata(Model model) {
		
		List<Product> p=service.display();
		System.out.println("1");
		System.out.println(p.size());
		for (Product x:p) {
			System.out.println(x.getId()+x.getP_name()+x.getP_Price());
		}
		
		model.addAttribute("products", p);
		return "index";
		
	}
	
	@RequestMapping ("/add")
	public String AddData(Product P) {
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter details");
		String name=scanner.next();
		Float price=scanner.nextFloat();
		P.setP_name(name);
		P.setP_Price(price);
		
		service.insertData(P);
		
		return "data added";
		
	}
	
	@RequestMapping ("/postman")
	public String postData(Product p) {
		
		service.insertData(p);
		return "DATA ADDED";
		
		
	}
	
	
	
}
