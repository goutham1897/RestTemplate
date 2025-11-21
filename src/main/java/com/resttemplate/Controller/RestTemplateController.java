package com.resttemplate.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
	@Autowired 
	RestTemplate rt;
	
	@GetMapping(value="/get")
	public String gethello() {
		String Url="http://localhost:8080/get";
		ResponseEntity<String> x=rt.exchange(Url,HttpMethod.GET,null,String.class);
		String a=x.getBody();
		return a;
	}
	@GetMapping(value="/get5/{a}/{b}")
	public String getEven(@PathVariable int a,@PathVariable int b) {
		String Url="http://localhost:8080/get5/"+a+"/"+b;//"http://localhost:8080/get5/20/30;
		ResponseEntity<String> x=rt.exchange(Url,HttpMethod.GET,null,String.class);
		String ba=x.getBody();
		return ba;
	}
	@GetMapping(value="/getAll")
	public List<PojoProduct> getMax1()
	{
		String Url="http://localhost:8081/getData1";
		ResponseEntity<List<PojoProduct>> x=rt.exchange(Url,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoProduct>>() {});
		List<PojoProduct> ab=x.getBody();
		return ab;
	}
	@GetMapping(value="geta")
	public PojoProduct getMax()
	{
		String Url="http://localhost:8081/maxSalary1";
		ResponseEntity <PojoProduct>x=rt.exchange(Url,HttpMethod.GET,null,new ParameterizedTypeReference <PojoProduct>() {});
		PojoProduct ab=x.getBody();
		return ab;
	}


	
}
