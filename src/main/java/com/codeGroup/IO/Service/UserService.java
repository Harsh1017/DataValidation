package com.codeGroup.IO.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.StreamingHttpOutputMessage.Body;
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
	public ResponseEntity<String> deleteById(Long id) {
		 if (userRepo.existsById(id)) {
		        userRepo.deleteById(id);
		        return ResponseEntity.status(HttpStatus.OK)
		        		.body("User deleted successfully");
		    } else {
		      return	ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("User not found");
		    }
		
	}
}
