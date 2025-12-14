package com.instaapi.controller;

import com.instaapi.exception.UserException;
import com.instaapi.models.User;
import com.instaapi.service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserServices userServices;

    /**
     * GET USER BY ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        try {
            User user = userServices.getUserById(id);
            user.setPassword(null); // Do not return password
            return ResponseEntity.ok(user);
        } catch (UserException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * UPDATE USER PROFILE
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        try {
            User user = userServices.updateUser(id, updatedUser);
            user.setPassword(null); // Do not return password
            return ResponseEntity.ok(user);
        } catch (UserException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * FOLLOW USER
     */
    @PostMapping("/{id}/follow/{followId}")
    public ResponseEntity<?> followUser(@PathVariable Long id, @PathVariable Long followId) {
        try {
            userServices.followUser(id, followId);
            return ResponseEntity.ok("Followed user successfully");
        } catch (UserException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * UNFOLLOW USER
     */
    @PostMapping("/{id}/unfollow/{unfollowId}")
    public ResponseEntity<?> unfollowUser(@PathVariable Long id, @PathVariable Long unfollowId) {
        try {
            userServices.unfollowUser(id, unfollowId);
            return ResponseEntity.ok("Unfollowed user successfully");
        } catch (UserException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /**
     * GET FOLLOWERS
     */
    @GetMapping("/{id}/followers")
    public ResponseEntity<?> getFollowers(@PathVariable Long id) {
        try {
            List<User> followers = userServices.getFollowers(id);
            followers.forEach(u -> u.setPassword(null));
            return ResponseEntity.ok(followers);
        } catch (UserException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    /**
     * GET FOLLOWING
     */
    @GetMapping("/{id}/following")
    public ResponseEntity<?> getFollowing(@PathVariable Long id) {
        try {
            List<User> following = userServices.getFollowing(id);
            following.forEach(u -> u.setPassword(null));
            return ResponseEntity.ok(following);
        } catch (UserException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
