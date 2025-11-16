package com.task.Users.Management.App.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.task.Users.Management.App.entity.Users;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users,Long> {
	 @Query("SELECT u FROM Users u WHERE u.full_name = :full_name")
	Users findByName(@Param("full_name") String full_name);
}
