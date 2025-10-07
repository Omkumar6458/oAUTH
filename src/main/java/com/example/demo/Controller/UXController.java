package com.example.demo.Controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

@Controller
public class UXController {

	@Autowired
    private RestTemplate restTemplate;
	
	 @GetMapping("/Prodi")
	 public String showProd(Model model) {
		  String url = "http://USERSERVICE-1/Prod"; 
	     List<Map<String, Object>> products = Arrays.asList(restTemplate.getForObject(url, Map[].class));
	     model.addAttribute("products", products);
	     return "Products"; // create products.html
	 }
	 
	 @GetMapping("/showUsers")
	    public String showUsers(Model model) {
	        String url = "http://USERSERVICE/USER"; 
	        List<Map<String, Object>> users = Arrays.asList(restTemplate.getForObject(url, Map[].class));
	        model.addAttribute("users", users);
	        return "users"; // renders users.html
	    }
	 
	 @GetMapping("/home")
	    public String home() {
	        return "index"; 
	    }
	 
	 
	 
}
