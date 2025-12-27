package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException.NotFound;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    
    

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User>createUser(@RequestBody User u)
    {
        try{
            User user=userService.createUser(u);
            return ResponseEntity.status(201).body(user);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<User>>getAllUsers(){
        try{
            List<User>users=userService.getAllUsers();
            return ResponseEntity.status(200).body(users);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<User>getUserById(@PathVariable Long id){
        try{
            User user=userService.getUserById(id);
            return ResponseEntity.status(200).body(user);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<User>updateUser(@PathVariable Long id,@RequestBody User user)
    {
        try{
            User updateUser=userService.updateUser(id,user);
            return ResponseEntity.status(200).body(updateUser);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    
    @GetMapping("/role/{role}")
    public ResponseEntity<?>getUserByRole(@PathVariable String role){
        try{
            List<User> user=userService.getUserByRole(role);
            return ResponseEntity.status(200).body(user);
           
            
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(e.getMessage());
        }
            
    }

    @GetMapping("/username/{username}/role/{role}")
    public ResponseEntity<List<User>>getUserByUserNameAndRole(@PathVariable String username,@PathVariable String role){
    //     try{
    //         List<User> user=userService.getUserByUserNameAndRole(username,role);
    //         if(!user.isEmpty()){
    //             return ResponseEntity.status(200).body(user);
    //         }
    //         else
    //         {
    //         return ResponseEntity.status(204).body(user);
    //         }
    //     }
    //     catch(Exception e){
    //         return ResponseEntity.status(500).build();
    //     }
    // }

    try{
            List<User> user=userService.getUserByUserNameAndRole(username,role);
            return ResponseEntity.status(200).body(user);
        }
        catch(RuntimeException e)
        {
        return ResponseEntity.status(404).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(404).build();
        }
    }

    @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteUser(@PathVariable("id") Long userId){
            try{
                userService.deleteUser(userId);
                return ResponseEntity.status(204).build();
            }
            catch(Exception e)
            {
                return ResponseEntity.status(500).build();
            }
        }

}
