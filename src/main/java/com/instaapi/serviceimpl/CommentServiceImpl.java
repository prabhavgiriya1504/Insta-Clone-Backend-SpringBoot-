package com.instaapi.serviceimpl;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instaapi.models.Comment;
import com.instaapi.models.Post;
import com.instaapi.models.User;
import com.instaapi.repository.CommentRepository;
import com.instaapi.repository.PostRepository;
import com.instaapi.repository.UserRepository;
import com.instaapi.service.CommentService;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * ADD COMMENT TO POST
     */
    @Override
    public Comment addComment(Long postId, Long userId, String text) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = new Comment();
        comment.setUser(user);
        comment.setPost(post);
        comment.setText(text);

        return commentRepository.save(comment);
    }

    /**
     * GET COMMENTS OF A POST
     */
    @Override
    public List<Comment> getCommentsByPost(Long postId) {

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        return commentRepository.findByPostOrderByCreatedAtAsc(post);
    }

    @Override
    public void deleteComment(Long commentId, Long userId) {

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        Post post = comment.getPost();

        // Case 1: Comment owner
        if (comment.getUser().getId().equals(userId)) {
            commentRepository.delete(comment);
            return;
        }

        // Case 2: Post owner
        if (post.getUser().getId().equals(userId)) {
            commentRepository.delete(comment);
            return;
        }

        throw new RuntimeException("You are not authorized to delete this comment");
    }
}

