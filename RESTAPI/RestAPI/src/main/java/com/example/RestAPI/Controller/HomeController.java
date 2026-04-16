package com.example.RestAPI.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.sql.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.RestAPI.Entity.Employees;
import com.example.RestAPI.Service.RestServiceImpl;

@RestController
@RequestMapping("/")
public class HomeController {
	
	
	@Autowired
	RestServiceImpl restserv;
	
	@PostMapping("/register")
	public String showform(@RequestBody Employees emp)
	{
		System.err.println(emp);
		String msg=restserv.isSave(emp);
	
		return msg;	
	}
	
	@GetMapping("/show")
	public List<Employees> showData()
	{
		
		return restserv.getAllEmployees();
	}
	
	@GetMapping("/get/{id}")
	public Optional<Employees> getById(@PathVariable int id)
	{
		System.err.println(id);
		return restserv.getDataById(id);
	}
	
	//below API is for update data using PUT method, PUT update whole record
	
//	@PutMapping("/update")
//	public String updateUser(@RequestBody Employees employee)
//	{
//		String msg=restserv.updateDetails(employee);
//		return "msg";
//	}
	
	// below API is for PATCH method, PATCH update specific record
	@PatchMapping("/update/{id}")
	
													//here update is map which contain data in key&value pair and this data comes from AJAX. at there we write data: JSON.stringigy(obj);
	public String updateUser(@PathVariable int id, @RequestBody Map<String, Object> updates)
	{
		String msg=restserv.updateUser(id, updates);
		return msg;
		
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteUser(@PathVariable int id)
	{
		String msg=restserv.isDeletebyId(id);
		return msg;
	}
	
	@GetMapping("/search")
	public List<Employees> searchByName(@RequestParam("name") String name)
	{
		return restserv.seachByName(name);
	}

	
}
