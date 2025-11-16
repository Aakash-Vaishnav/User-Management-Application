package com.task.Users.Management.App.service;

import java.util.List;
import java.util.Optional;

import com.task.Users.Management.App.repository.UsersRepository;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.task.Users.Management.App.entity.Users;

@Service
public class UserService {

	@Autowired
	private UsersRepository userResp;

	private static final Logger log = Logger.getLogger(UserService.class); //Log4j

	//List of users
	public List<Users> getAllUsers(){ //findAll()
		log.debug("Finding all Users(Service Class): " +userResp.findAll()); //debug - findAll();
		return userResp.findAll();
	}



	//add
	public Users addUsers(Users us){ //added testcases
		if(us.getPhone().length()!=10){
			log.debug("Invalid Entry:- phone number is not equal to 10"); //debug - invalid phone
			throw new IllegalArgumentException("Phone number should be equal to 10 digits");
		}
		if(!us.getEmail().endsWith(".com") ||!us.getEmail().contains("@")){
			log.debug("Invalid Entry:- Email id is not correct!"); //debug - invalid email
			throw new IllegalArgumentException("Please enter email correctly");
		}
		if(!us.getFull_name().matches("[a-zA-z]+")){
			log.debug("Invalid Entry:- Names does not contains numbers or characters");//debug -  invalid name
			throw new IllegalArgumentException("Invalid Name(only Alphabets)");
		}
		log.debug("Saving a User(Service Class): " +userResp.save(us)); //debug - Save users;
	return userResp.save(us);	
	}




	//searchbyid
	public Users searchByID(Long id) {
		log.debug("Finding User by id(Service Class): " + id); //debug - search user by Id
		Optional<Users> searchId = userResp.findById(id);
		if (searchId.isPresent()) {
			Users user = searchId.get();
			log.debug("User found: " + user); //debug - user found
			return user;
		} else {
			log.debug("User not found with id: " + id);
			throw new UserNotFoundException("No user Found"); //debug - no user found
		}
	}



	//search by name
	public Users searchByName(String name) {
		Users searchName = userResp.findByName(name);
		log.debug("Finding User by Name(Service Class): " +searchName); //debug - findbyName;
		if(searchName==null){
			log.debug("No user found with "+name); //debug - no user found
			throw new UserNotFoundException("No user found");
		}
		return searchName;
	}
	
	//delete
	public  Users deleteDetail(Long id) {
		Optional<Users> deleteId = userResp.findById(id);
		log.debug("Selected User for deletion: "+deleteId); //debug - selected
		if (deleteId.isPresent()) {
			Users user = deleteId.get();
			log.debug("User found: " + user); //debug - user found
			return user;
		} else {
			log.debug("User not found with id: " + id); //debug - user not found
			throw new UserNotFoundException("No user Found");
		}
	}

	public  Users deleteUsers(Long id){
		Optional<Users> delusers = userResp.findById(id);
		if(delusers.isPresent()){
			userResp.deleteById(id);
			log.debug("Deleted User: "+delusers); //debug - deleted user
			return delusers.get();
		}
		else {
			log.debug("User not Found!");
			throw new UserNotFoundException("No user Found");//debug - no user found
		}
	}

	
	

	//update
	public  Users getUserById(Long id) {
		log.debug("Selected User for Update: "+userResp.findById(id)); //selected
		Optional<Users> UpId = userResp.findById(id);
		if (UpId.isPresent()) {
			Users user = UpId.get();
			log.debug("User found: " + user); //debug - user found
			return user;
		} else {
			log.debug("User not found with id: " + id); //debug - user not found
			throw new UserNotFoundException("No user Found");
		}    }
  
	public  Users updateUsers(Users us){
		log.debug("Updated User: "+userResp.save(us)); //debug - updated
		if(us.getPhone().length()!=10){ //debug - invalid phone number
			log.debug("Invalid Entry:- phone number is not equal to 10");
			throw new IllegalArgumentException("Phone number should be equal to 10");
		}
		if(!us.getEmail().endsWith(".com") ||!us.getEmail().contains("@")){
			log.debug("Invalid Entry:- Email id is not correct!"); //debug - invalid email
			throw new IllegalArgumentException("Please enter email correctly");
		}
		if(!us.getFull_name().matches("[a-zA-z]+")){
			log.debug("Invalid Entry:- Names does not contains numbers or characters"); //debug - invalid name
			throw new IllegalArgumentException("Invalid Name(only Alphabets)");
		}
		return userResp.save(us);	
		}
		
}
