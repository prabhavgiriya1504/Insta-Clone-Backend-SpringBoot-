package com.instaapi.service;


import java.util.List;
import com.instaapi.models.Post;
import java.util.List;

import com.instaapi.models.Comment;

public interface CommentService {

    // Addd commet on a post
    Comment addComment(Long postId, Long userId, String text);

    // get all comments of a post
    List<Comment> getCommentsByPost(Long postId);
    
    //del the comment
    void deleteComment(Long commentId, Long userId);

}


