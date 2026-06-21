package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Posts;
import com.example.demo.Entity.Users;

@Repository
public interface postsRepository extends  JpaRepository<Posts,Long>{
	Posts findByTitle(String title);
	List<Posts> findByUser(Users user);
	
}
