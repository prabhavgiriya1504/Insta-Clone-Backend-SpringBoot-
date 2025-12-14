package com.instaapi.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;

import com.instaapi.models.Post;
import com.instaapi.models.User;

public interface PostRepository extends JpaRepository<Post, Long> {

	List<Post> findByUser(User user);

    List<Post> findByUserInOrderByCreatedAtDesc(Set<User> users);
}
