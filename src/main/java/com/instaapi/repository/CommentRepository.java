package com.instaapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.instaapi.models.Comment;
import com.instaapi.models.Post;

public interface CommentRepository extends JpaRepository<Comment, Long> {

	List<Comment> findByPostOrderByCreatedAtAsc(Post post);
}
