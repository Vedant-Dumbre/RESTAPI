package com.example.RestAPI.Service;

import com.example.RestAPI.Entity.Employees;
import java.util.*;

public interface RestService {
	
	public String isSave(Employees emp);
	List<Employees> getAllEmployees();
	public Optional<Employees> getDataById(int id);
	
	//below method is used to update data using PUT method where we pass the whole object containing all fields 
	// public String updateDetails(Employees emp);
	public String isDeletebyId(int id);
	public String updateUser(int id, Map<String, Object> updates);
	public List<Employees> seachByName(String name);

}
