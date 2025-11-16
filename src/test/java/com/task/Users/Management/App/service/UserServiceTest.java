package com.task.Users.Management.App.service;

import com.task.Users.Management.App.entity.Users;
import com.task.Users.Management.App.repository.UsersRepository;
import org.apache.catalina.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UsersRepository userResp;

    @InjectMocks
    UserService userService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllUsersTestSuccess() {
        Users us = new Users(1L,"abc1","abc1@gmail.com","1231231234"); //list of users
        Users us1 = new Users(2L,"abc2","abc2gmail.com","1231231235");
        List<Users> userlist = Arrays.asList(us,us1);
        when(userResp.findAll()).thenReturn(userlist);
        List<Users> result = userService.getAllUsers();
        System.out.println("Result" + result);
        assertEquals(2,result.size());
        assertEquals(1L,result.get(0).getId());
        assertEquals("abc2",result.get(1).getFull_name());
    }

    @Test
    void addUsersTestSuccess() {
        Users us = new Users(111L,"abcd","abcd@gmail.com","9003785654"); //added User!
        when(userResp.save(us)).thenReturn(us);
        Users result = userService.addUsers(us);
        System.out.println("Results: "+result);
        assertEquals(us,userService.addUsers(us));

    }

    @Test
    void addUsersPhoneTestError() {
        Users us = new Users(111L,"abcd","abcd@gmail.com","12312312345");//invalid phone number
        try{
            Users result = userService.addUsers(us);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            assertEquals("Phone number should be equal to 10 digits",e.getMessage());
        }
    }

    @Test
    void addUsersMailTestError() {
        Users us = new Users(111L,"abcd","abcdgmailcom","1231231234");//invalid mailId
        try {
            Users result = userService.addUsers(us);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            assertEquals("Please enter email correctly",e.getMessage());
        }
    }
    @Test
    void addUsersMailTestError1() {
        Users us = new Users(111L,"abcd","abcdgmail.com","1231231234");//invalid mailId
        try {
            Users result = userService.addUsers(us);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            assertEquals("Please enter email correctly",e.getMessage());
        }
    }

    @Test
    void addUsersNameTestError() {
        Users us = new Users(111L,"abcd1@","abcd@gmail.com","1231231234");//invalid mailId
        try {
            Users result = userService.addUsers(us);
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            assertEquals("Invalid Name(only Alphabets)",e.getMessage());
        }
    }

    @Test
    void searchbyIDTestSuccess() {
        Users us1 = new Users(2L,"abc2","abc2@gmail.com","1231231235");
        when(userResp.findById(2L)).thenReturn(Optional.of(us1)); //mock to us
        Users result = userService.searchByID(2L); //output of us
        System.out.println("Result: "+result);
        assertEquals(us1,userService.searchByID(2L)); //compare
    }

    @Test
    void searchbyIDTestError() {
        try {
            Users result = userService.searchByID(null); //output =  null
        }catch (UserNotFoundException e){
            System.out.println(e.getMessage());
                assertEquals("No user Found",e.getMessage());
             }
    }

    @Test
    void searchByNameTestSuccess(){
        Users us = new Users(1L,"abc1","abc1@gmail.com","1231231234");
        String full_name = "abc2"; //setting us
        when(userResp.findByName(full_name)).thenReturn(us); //mocks to us
        Users result = userService.searchByName(full_name); //output of us
        System.out.println("Result: "+result);
        assertEquals(us,userService.searchByName(full_name));//compare
    }

    @Test
    void searchByNameTestError(){
        try {
            when(userResp.findByName(null)).thenReturn(null); //mocks to null
            Users result = userService.searchByName(null); //output == null
        }catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
            assertEquals("No user found",e.getMessage());
        }
    }

    @Test
    void deleteDetailTestSuccess() {
        Users us1 = new Users(2L,"abc2","abc2@gmail.com","1231231235");
        when(userResp.findById(2L)).thenReturn(Optional.of(us1)); //mocks to us1
        Users result = userService.deleteDetail(2L); //output of us1
        System.out.println("Result: "+result);
        assertEquals(us1,userService.deleteUsers(2L));//compare
    }

    @Test
    void deleteDetailTestError(){
        try {
            Users result = userService.deleteDetail(null); //output =  null
        }catch (UserNotFoundException e){
            System.out.println(e.getMessage());
            assertEquals("No user Found",e.getMessage());
        }
    }

    @Test
    void deleteUsersTestSuccess() {
        Users us = new Users(1L,"abcd","abcd@gmail.com","1231231234");
        when(userResp.findById(1L)).thenReturn(Optional.of(us));
        doNothing().when(userResp).deleteById(1L);
        Users result = userService.deleteUsers(1L);
        assertEquals(us,result);

    }

    @Test
    void deleteUsersTestError(){
        try {
            when(userResp.findById(null)).thenReturn(Optional.empty());
            Users result = userService.deleteUsers(null);
        }catch (UserNotFoundException e){
            System.out.println(e.getMessage());
            assertEquals("No user Found",e.getMessage());
        }
    }

    @Test
    void getUserById() {
        Users us = new Users(1L,"abc1","abc1@gmail.com","1231231234");
        when(userResp.findById(1L)).thenReturn(Optional.of(us)); //mocks to us
        Users result = userService.getUserById(1L); //output of us
        System.out.println("Result: "+result);
        assertEquals(us,userService.getUserById(1L));//compare
    }

    @Test
    void getUserByIdTestError(){
        try {
            Users result = userService.getUserById(null); //output =  null
        }catch (UserNotFoundException e){
            System.out.println(e.getMessage());
            assertEquals("No user Found",e.getMessage());
        }
    }

    @Test
    void updateUsersTestSuccess() {
        Users us = new Users(111L,"abcd","abcd@gmail.com","9003785654");
        when(userResp.save(us)).thenReturn(us);
        Users result = userService.updateUsers(us);
        System.out.println("Results: "+result);
        assertEquals(us,userService.updateUsers(us));
    }

    @Test
    void updateUsersPhoneTestError() {
        Users us = new Users(111L,"abcd","abcd@gmail.com","12312312345");//invalid phone number
        try{
            Users result = userService.updateUsers(us);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            assertEquals("Phone number should be equal to 10",e.getMessage());
        }
    }

    @Test
    void updateUsersMailTestError() {
        Users us = new Users(111L,"abcd","abcdgmailcom","1231231234");//invalid mailId
        try {
            Users result = userService.updateUsers(us);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            assertEquals("Please enter email correctly",e.getMessage());
        }
    }

    @Test
    void updateUsersMailTestError1() {
        Users us = new Users(111L,"abcd","abcdgmail.com","1231231234");//invalid mailId
        try {
            Users result = userService.updateUsers(us);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            assertEquals("Please enter email correctly",e.getMessage());
        }
    }

    @Test
    void updateUsersNameTestError() {
        Users us = new Users(111L,"abcd1@","abcd@gmail.com","1231231234");//invalid mailId
        try {
            Users result = userService.updateUsers(us);
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            assertEquals("Invalid Name(only Alphabets)",e.getMessage());
        }
    }
}