package spring.demo.controllers;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.demo.models.User;
import spring.demo.services.UserService;
import spring.demo.services.UserServiceInterface;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;

@RestController
public class UserController {

    private final UserServiceInterface userService;


    public UserController(@Qualifier("UserService") UserServiceInterface userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.of(Optional.of(userService.getUsers()));
    }

    @GetMapping("/users/{name}")
    public ResponseEntity<User> getUser(@PathVariable  String name){
        User selectedUser = userService.getUser((name));

        if(selectedUser!=null)
           return ResponseEntity.of(Optional.of(selectedUser));

        return  ResponseEntity.notFound().build();
    }

    @PostMapping("/users")
    public ResponseEntity<HttpStatus> createUser(@RequestBody User user) throws URISyntaxException {

        userService.createUser((user));

        return ResponseEntity.created(new URI("/users/"+user.getFirstName())).build();

    }
}
