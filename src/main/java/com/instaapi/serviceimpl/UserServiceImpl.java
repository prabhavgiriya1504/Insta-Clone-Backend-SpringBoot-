package com.instaapi.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.instaapi.exception.UserException;
import com.instaapi.models.User;
import com.instaapi.repository.UserRepository;
import com.instaapi.service.UserServices;

@Service
public class UserServiceImpl implements UserServices {

    @Autowired
    private UserRepository userRepository;

    /**
     * GET USER BY ID
     */
    @Override
    public User getUserById(Long userId) throws UserException {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found with id: " + userId));
    }

    /**
     * GET USER BY EMAIL (Used by Auth / JWT)
     */
    @Override
    public User getUserByEmail(String email) throws UserException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserException("User not found with email: " + email));
    }

    /**
     * UPDATE USER PROFILE
     */
    @Override
    public User updateUser(Long userId, User updatedUser) throws UserException {

        User existingUser = getUserById(userId);

        if (updatedUser.getUsername() != null) {
            existingUser.setUsername(updatedUser.getUsername());
        }

        if (updatedUser.getDob() != null) {
            existingUser.setDob(updatedUser.getDob());
        }

        

        return userRepository.save(existingUser);
    }

    /**
     * FOLLOW USER
     */
    @Override
    public void followUser(Long userId, Long followUserId) throws UserException {

        if (userId.equals(followUserId)) {
            throw new UserException("User cannot follow himself");
        }

        User user = getUserById(userId);
        User followUser = getUserById(followUserId);

        user.getFollowing().add(followUser);
        followUser.getFollowers().add(user);

        userRepository.save(user);
        userRepository.save(followUser);
    }

    /**
     * UNFOLLOW USER
     */
    @Override
    public void unfollowUser(Long userId, Long unfollowUserId) throws UserException {

        User user = getUserById(userId);
        User unfollowUser = getUserById(unfollowUserId);

        user.getFollowing().remove(unfollowUser);
        unfollowUser.getFollowers().remove(user);

        userRepository.save(user);
        userRepository.save(unfollowUser);
    }

    /**
     * GET FOLLOWERS
     */
    @Override
    public List<User> getFollowers(Long userId) throws UserException {
        return List.copyOf(getUserById(userId).getFollowers());
    }

    /**
     * GET FOLLOWING
     */
    @Override
    public List<User> getFollowing(Long userId) throws UserException {
        return List.copyOf(getUserById(userId).getFollowing());
    }
}
