package com.ems.ems;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	@Autowired
	private final EmployeeRepository repo;

	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;
	}

	public List<Employee> findAll() {

		return repo.findAll();
	}
	
	public Employee save(Employee e) {
		return repo.save(e);
	}
	
	public Optional<Employee> findById(Long id){
		return repo.findById(id);
	}
	
	public void deleteById(Long id ) {
		repo.deleteById(id);
	}

}
