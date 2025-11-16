package com.task.Users.Management.App.controller;

import com.task.Users.Management.App.entity.Users;
import com.task.Users.Management.App.service.UserNotFoundException;
import com.task.Users.Management.App.service.UserService;
import org.apache.catalina.User;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")

public class AppController {
	private static final Logger log = org.apache.log4j.Logger.getLogger(AppController.class); //log4j
	//private static final Logger log = LoggerFactory.getLogger(AppController.class); //Using SLF4J

	@Autowired
	private UserService userSer;
	
	//read
	@GetMapping("/userslist")
	public ResponseEntity<List<Users>> getAllUsers(){
		try{
		log.debug("List of Users: " + userSer.getAllUsers()); //debug - list of users
			List<Users> listUsers = userSer.getAllUsers();
		return ResponseEntity.ok(listUsers);
		}
		catch (UserNotFoundException e){
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	//create
	@PostMapping("/addusers")
	public ResponseEntity<Users> addUsers(@RequestBody Users us){
		Users savedUser = null;
		try {
			savedUser = userSer.addUsers(us);
			log.debug("User Added: " + savedUser); //debug - add users
			return ResponseEntity.ok(savedUser);
		}
		catch (IllegalArgumentException e){
				log.debug("Incorrect Entry of Users" + savedUser);
				return ResponseEntity.badRequest().build();
		}
	}
	
	//search
	@GetMapping("/searchusers/{id}")
	public ResponseEntity<Users> searchbyId(@PathVariable Long id){
		try {
			Users searchUser = userSer.searchByID(id);
			log.debug("Searched User: "+ searchUser); //debug - search users
			return ResponseEntity.ok(searchUser);
		}
		catch (UserNotFoundException e) {
				log.debug("Invalid search!");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	
	//search by name
	@GetMapping("/searchusers/full_name")
			public ResponseEntity<Users> searchbyName(@RequestParam("full_name") String full_name) {
				try {
			Users searchUser = userSer.searchByName(full_name);
			log.debug("Searched User byName: "+searchUser); //debug - search users
			return ResponseEntity.ok(searchUser);
		}
		catch (UserNotFoundException e) {
				log.debug("Invalid search!");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
	

	//delete 
	@GetMapping("/deleteusers/{id}")
	public ResponseEntity<Users> deleteDetails(@PathVariable Long id){
		try{
		Users deleteUserShow = userSer.deleteDetail(id);
		log.debug("Selected Deletion of User: "+deleteUserShow); //debug - selection
		return ResponseEntity.ok(deleteUserShow);
		}
		catch (UserNotFoundException e) {
				log.debug("User not found!");
				return ResponseEntity.badRequest().build();
		}
	}
	//Delete conformation!
	@DeleteMapping("/deleteusers/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id) {
		try {
			Users deletedUser = userSer.deleteUsers(id);
			log.debug("Deleted user successfully: "+deletedUser);
			return ResponseEntity.ok("User deleted successfully: " + deletedUser); //debug - delete users
		} catch (UserNotFoundException e) {
			log.debug("User not found!");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	//update operation
	
	//getting id
	@GetMapping("/updateusers/{id}")
	public ResponseEntity<Users> getUserById(@PathVariable Long id) {
		try {
			Users getuserId = userSer.getUserById(id);
			log.debug("Selected Updating of User: "+getuserId); //debug - selection
			return ResponseEntity.ok(getuserId);
		}
		catch (UserNotFoundException e) {
				log.debug("User not found!");
				return ResponseEntity.badRequest().build();
		}
	}
	//updating
	@PostMapping("/updateusers/{id}")
	public ResponseEntity<Users> updateUsers(@RequestBody Users us, @PathVariable Long id){
		try {
			Users Upuser = userSer.updateUsers(us);
			log.debug("Updated User: "+Upuser); //debug - update users
			return ResponseEntity.ok(Upuser);
		}
		catch (IllegalArgumentException e) {
				log.debug("Invalid Update:");
				return ResponseEntity.badRequest().build();
		}
	}

}
