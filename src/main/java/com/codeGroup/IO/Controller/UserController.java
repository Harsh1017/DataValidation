package com.codeGroup.IO.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeGroup.IO.DTO.UserRequest;
import com.codeGroup.IO.Entity.User;
import com.codeGroup.IO.Exception.UserNotFoundException;
import com.codeGroup.IO.Service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/v1/user")
public class UserController {
	@Autowired
	private UserService service;
	@GetMapping("/all")
	  public ResponseEntity<List<User>> fetchAll() {
		  return ResponseEntity.ok( service.getAll());
	  }
	@PostMapping("/Save")
	public ResponseEntity<User> saveUser(@Valid @RequestBody UserRequest userRequest) {
		return new ResponseEntity<User>(service.saveUser(userRequest),HttpStatus.CREATED);
	}
	@GetMapping("/fetchById/{id}")
	  public ResponseEntity<User> findById(@PathVariable Long id) throws UserNotFoundException {
		  return  ResponseEntity.ok(service.findById(id));
	  }
	@DeleteMapping("/fetchById/{id}")
     public ResponseEntity<String>  deleteById(@PathVariable Long id) {
    	 return service.deleteById(id);
     }
}
