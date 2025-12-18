package com.codeGroup.IO.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeGroup.IO.DTO.UserRequest;
import com.codeGroup.IO.Entity.User;
import com.codeGroup.IO.Exception.UserNotFoundException;
import com.codeGroup.IO.Repository.UserRepo;

@Service
public class UserService {
	@Autowired
    UserRepo userRepo;
	
	public User saveUser(UserRequest userRequest) {
		User user=User.build(null, userRequest.getName(),
		        userRequest.getEmail(),
		        userRequest.getMobileNo(),
		        userRequest.getGender(),
		        userRequest.getNationality()==null?"Indian": userRequest.getNationality()
		    );
		
		return userRepo.save(user);
	}
	public List<User> getAll(){
		 return userRepo.findAll();
		
	}
	public User  findById(Long id) throws UserNotFoundException {
		return userRepo.findById(id)
		.orElseThrow(() ->
        new UserNotFoundException("User not found with id: " + id));
	}
}
