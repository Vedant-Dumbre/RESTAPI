package com.example.RestAPI.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.RestAPI.Entity.Employees;
import com.example.RestAPI.Repository.RestRepository;

@Service
public class RestServiceImpl implements RestService {

	@Autowired
	RestRepository restrepo;
	
	@Override
	public String isSave(Employees emp) {
		
		if(emp.getAge()<18)
		{
			return "Age should be greater than 18";
		}
		else
		{
			restrepo.save(emp);
			return "User save successfully";
		}
	}

	@Override
	public List<Employees> getAllEmployees() {
		
		return restrepo.findAll();
	}

	@Override
	public Optional<Employees> getDataById(int id) {
		
		return restrepo.findById(id);
	}

	
	// below method is used to udpate data using PUT method
//	@Override
//	public String updateDetails(Employees emp) {
//		
//		restrepo.save(emp);
//		return "Data updated Successfully";
//	}

	@Override
	public String isDeletebyId(int id) {
		
		restrepo.deleteById(id);
		return "Deleted Successfully";
	}

	@Override
	public String updateUser(int id, Map<String, Object> updates) {
		
		//first we find user data using id
		Employees emp=restrepo.findById(id).orElseThrow(()->new RuntimeException("Student Not Found"));
		
		// updates is map contain data in key&value pair here key will be form field and value will be data in that field
		updates.forEach((key,value)->{
			
			switch(key)
			{
			case "name": 
				emp.setName((String) value);
				break;
			case "email":
				emp.setEmail((String) value);
				break;
			case "age":
				emp.setAge(Integer.parseInt((String) value));
				break;
			}
				
			
		});
		
		restrepo.save(emp);
		return "Data Updated Successfully";
	}

	@Override
	public List<Employees> seachByName(String name) {
		
		return restrepo.findByNameContaining(name);
	}

}
