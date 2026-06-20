package com.example.demo.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Users;

@Repository
public interface UsersRepository extends CrudRepository<Users,Long>{
	Users findByUsername(String username);
}
