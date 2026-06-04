package Tester.newspring;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Mycontroller {
	
	@RequestMapping("/a")
	public String Call() {
		
		System.out.println("Called");
		
		return "index";
		
	}
	@RequestMapping("/new")
		public String Abc() {
		System.out.println("called +1");
		return "new";
	}
	
}
