package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User createUser(User user)
    {
        return userRepo.save(user);
    }

    public List<User> getAllUsers()
    {
        return userRepo.findAll();
    }

    public User getUserById(Long id)
    {
        Optional<User>user=userRepo.findById(id);
        if(user.isPresent()){
            return user.get();
        }
        else{
            throw new RuntimeException("User not found");
        }
    }

    public User updateUser(Long id,User updatedUser){
        User existingUser=userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setRole(updatedUser.getRole());

        return userRepo.save(existingUser);
    }


    public List<User> getUserByRole(String role){
        Optional<List<User>>user=userRepo.findUserByRole(role);
        if(user.isPresent() && !user.get().isEmpty()){  
            return user.get();
        }
        else{
            throw new RuntimeException("No users found with role: "+role);
        }
    }

    public List<User> getUserByUserNameAndRole(String username,String role){
        List<User>user=userRepo.findUserByUsernameAndRole(username,role);
        if(user.isEmpty()){
            throw new RuntimeException("User not found");
            
        }
        return user;
    }

    public void deleteUser(Long userId){
        if(!userRepo.existsById(userId)){
            throw new RuntimeException("User not found");
        }
        userRepo.deleteById(userId);
    }
    
}
