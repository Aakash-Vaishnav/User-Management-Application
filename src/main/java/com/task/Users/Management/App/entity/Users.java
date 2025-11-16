package com.task.Users.Management.App.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity 
@Data
@Table(name="users")
@AllArgsConstructor
@RequiredArgsConstructor
public class Users{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
    private String full_name;
    private String email;
    private String phone;


    @Override
     public String toString() {
        return "Users{" +
                "Id=" + Id +
                ", full_name='" + full_name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
