package com.ems.ems;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	private final EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		this.service = service;
		
	}
	
	@GetMapping
	public List<Employee> all(){
		return service.findAll();
	}
	
	@GetMapping("/{id}")
	public Optional<Employee> get(@PathVariable Long id) {
		return service.findById(id);
		
	}
	
	@PostMapping
	public ResponseEntity<Employee> create(@RequestBody Employee e){
		Employee saved=service.save(e);
		return ResponseEntity.created(URI.create("/employees/"+saved.getId())).body(saved);
		
	}
	

	@PutMapping("/{id}")
	public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody
	Employee e) {
	return service.findById(id).map(existing -> {
	existing.setFirstName(e.getFirstName());
	existing.setLastName(e.getLastName());
	existing.setEmail(e.getEmail());
	existing.setDepartment(e.getDepartment());
	return ResponseEntity.ok(service.save(existing));
	}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}	

}
