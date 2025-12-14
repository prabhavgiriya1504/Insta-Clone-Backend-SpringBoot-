package com.instaapi.service;

import java.util.List;

import com.instaapi.exception.UserException;
import com.instaapi.models.User;

public interface UserServices {

    User getUserById(Long userId) throws UserException;

    User getUserByEmail(String email) throws UserException;

    User updateUser(Long userId, User user) throws UserException;

    void followUser(Long userId, Long followUserId) throws UserException;

    void unfollowUser(Long userId, Long unfollowUserId) throws UserException;

    List<User> getFollowers(Long userId) throws UserException;

    List<User> getFollowing(Long userId) throws UserException;
}
