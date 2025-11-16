package com.task.Users.Management.App.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.task.Users.Management.App.entity.Users;
import com.task.Users.Management.App.service.UserNotFoundException;
import com.task.Users.Management.App.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AppController.class) //autoconfigures all the requirement for web mvc testing
class AppControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    private UserService userSer;

    @InjectMocks
    private AppController appController;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(appController).build();
    }

    @Test
    void getAllUsersTestSuccess() throws Exception {
        Users us = new Users(1L,"abc1","abc1@gmail.com","1231231234"); //list of users
        Users us1 = new Users(2L,"abc2","abc2gmail.com","1231231235");
        List<Users> userlist = Arrays.asList(us,us1);
        when(userSer.getAllUsers()).thenReturn(userlist);
        mockMvc.perform(get("/users/userslist")
                .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk());
    }

    @Test
    void getAllUsersTestError() throws Exception {
        when(userSer.getAllUsers()).thenThrow(new UserNotFoundException("No user found"));
        mockMvc.perform(get("/users/userslist")
                .contentType(MediaType.APPLICATION_JSON)).andExpect(status().isNotFound());
    }

    @Test
    void addUsersTestSuccess() throws Exception {
        Users us = new Users(111L,"abcd","abcd@gmail.com","1231231234"); //added User!
        when(userSer.addUsers(us)).thenReturn(us);
        mockMvc.perform(post("/users/addusers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(us))).andExpect(status().isOk());
    }

    @Test
    void addUsersPhoneTestError() throws Exception { //Invalid Phone number!
        Users us = new Users(111L,"abcd","abcd@gmail.com","123123123456"); //added User!
           when(userSer.addUsers(us)).thenThrow(new IllegalArgumentException("Phone number should be 10 digits"));
           mockMvc.perform(post("/users/addusers").contentType(MediaType.APPLICATION_JSON)
                   .content(new ObjectMapper().writeValueAsString(us)))
                   .andExpect(status().isBadRequest());
    }

    @Test
    void addUsersMailTestError() throws Exception { //Invalid Email!
        Users us = new Users(111L,"abcd","abcdgmail.com","1231231234"); //added User!
        when(userSer.addUsers(us)).thenThrow(new IllegalArgumentException("Invalid mail"));
        mockMvc.perform(post("/users/addusers").contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(us)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void addUsersNameTestError() throws Exception { //Invalid Name!
        Users us = new Users(111L,"abc1","abc@gmail.com","1231231200"); //added User!
        when(userSer.addUsers(us)).thenThrow(new IllegalArgumentException("Invalid Name"));
        mockMvc.perform(post("/users/addusers").contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(us)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void searchbyIdTestSuccess() throws Exception {
        Users us = new Users(1L,"abc","abc1@gmail.com","1231231234");
        when(userSer.searchByID(1L)).thenReturn(us);
        mockMvc.perform(get("/users/searchusers/{id}",1L)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void searchbyIdTestError() throws Exception {
        when(userSer.searchByID(1L)).thenThrow(new UserNotFoundException("No user exist!"));
        mockMvc.perform(get("/users/searchusers/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void searchbyNameTestSuccess() throws Exception {
        Users us = new Users(1L,"abc","abc1@gmail.com","1231231234");
        String full_name = "abc";
        when(userSer.searchByName(full_name)).thenReturn(us);
        mockMvc.perform(get("/users/searchusers/full_name?full_name="+full_name)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void searchbyNameTestError() throws Exception {
        String full_name = "abcd";
        when(userSer.searchByName(full_name)).thenThrow(new UserNotFoundException("no user found"));
        mockMvc.perform(get("/users/searchusers/full_name?full_name="+full_name)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteDetailsTestSuccess() throws Exception {
        Users us = new Users(1L,"abc","abc1@gmail.com","1231231234");
        when(userSer.deleteDetail(1L)).thenReturn(us);
        mockMvc.perform(get("/users/deleteusers/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void deleteDetailsTestError() throws Exception {
        when(userSer.deleteDetail(1L)).thenThrow(new UserNotFoundException("No user found"));
        mockMvc.perform(get("/users//deleteusers/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteUserTestSuccess() throws Exception {
            Users us = new Users(1L,"abc","abc1@gmail.com","1231231234");
            Long id=1L;
            when(userSer.deleteUsers(id)).thenReturn(us);
            mockMvc.perform(delete("/users/deleteusers/{id}",id)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(new ObjectMapper().writeValueAsString(us)))
                    .andExpect(status().isOk());
    }
    @Test
    void deleteUserTestError() throws Exception {
        when(userSer.deleteUsers(1L)).thenThrow(new UserNotFoundException("No user found"));
        mockMvc.perform(delete("/users/deleteusers/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void getUserByIdTestSuccess() throws Exception {
        Users us = new Users(1L,"abc","abc1@gmail.com","1231231234");
        when(userSer.getUserById(1L)).thenReturn(us);
        mockMvc.perform(get("/users/updateusers/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void getUserByIdTestError() throws Exception {
        Users us = new Users(1L,"abc","abc1@gmail.com","1231231234");
        when(userSer.getUserById(1L)).thenThrow(new UserNotFoundException("No user found"));
        mockMvc.perform(get("/users/updateusers/{id}",1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateUsersTestSuccess() throws Exception {
        Users us = new Users(111L,"abcd","abcd@gmail.com","1231231234"); //added User!
        when(userSer.updateUsers(us)).thenReturn(us);
        mockMvc.perform(post("/users/updateusers/{id}",111L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(us))).andExpect(status().isOk());
    }

    @Test
    void updateUsersPhoneTestError() throws Exception {
        Users us = new Users(111L,"abcd","abcd@gmail.com","12312312345"); //Invalid Phone number
        when(userSer.updateUsers(us)).thenThrow(new IllegalArgumentException("Phone number should be 10 digits"));
        mockMvc.perform(post("/users/updateusers/{id}",111L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(us))).andExpect(status().isBadRequest());
    }

    @Test
    void updateUsersMailTestError() throws Exception {
        Users us = new Users(111L,"abcd","abcdmail.com","1231231234"); //Invalid Phone number
        when(userSer.updateUsers(us)).thenThrow(new IllegalArgumentException("Invalid Email"));
        mockMvc.perform(post("/users/updateusers/{id}",111L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(us))).andExpect(status().isBadRequest());
    }
    @Test
    void updateUsersNameTestError() throws Exception {
        Users us = new Users(111L,"abcd11","abcd@gmail.com","1231231234"); //Invalid Phone number
        when(userSer.updateUsers(us)).thenThrow(new IllegalArgumentException("Invalid Name"));
        mockMvc.perform(post("/users/updateusers/{id}",111L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(us))).andExpect(status().isBadRequest());
    }
}