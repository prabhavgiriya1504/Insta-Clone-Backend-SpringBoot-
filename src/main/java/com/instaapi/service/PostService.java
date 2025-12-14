package com.instaapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.instaapi.models.Post;


@Service
public interface PostService {

    // Create a new post
    Post createPost(Long userId, String imageUrl, String caption);

    // Get post by ID
    Post getPostById(Long postId);

    // Like a post
    void likePost(Long postId, Long userId);

    // Unlike a post
    void unlikePost(Long postId, Long userId);

    // Get posts of a user
    List<Post> getPostsByUser(Long userId);

    // Feed: posts from followed users
    List<Post> getFeed(Long userId);
}

