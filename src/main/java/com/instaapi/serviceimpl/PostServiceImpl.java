package com.instaapi.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instaapi.models.Post;
import com.instaapi.models.User;
import com.instaapi.repository.PostRepository;
import com.instaapi.repository.UserRepository;
import com.instaapi.service.PostService;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * CREATE POST
     */
    @Override
    public Post createPost(Long userId, String imageUrl, String caption) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = new Post();
        post.setUser(user);
        post.setImageUrl(imageUrl);
        post.setCaption(caption);

        return postRepository.save(post);
    }

    /**
     * GET POST BY ID
     */
    @Override
    public Post getPostById(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    /**
     * LIKE POST
     */
    @Override
    public void likePost(Long postId, Long userId) {

        Post post = getPostById(postId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        post.getLikedBy().add(user);
        postRepository.save(post);
    }

    /**
     * UNLIKE POST
     */
    @Override
    public void unlikePost(Long postId, Long userId) {

        Post post = getPostById(postId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        post.getLikedBy().remove(user);
        postRepository.save(post);
    }

    /**
     * GET POSTS BY USER
     */
    @Override
    public List<Post> getPostsByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository.findByUser(user);
    }

    /**
     * FEED: POSTS FROM FOLLOWED USERS
     */
    @Override
    public List<Post> getFeed(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository.findByUserInOrderByCreatedAtDesc(user.getFollowing());
    }
}
