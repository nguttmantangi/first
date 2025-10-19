package com.example.first;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")

public class MyController {
    public MyController(MyService myService) {
        this.myService = myService;
    }

    @Autowired
    private MyService myService;

    @GetMapping("/user/{id}")
    public User getUserById(@PathVariable String id) {
        return myService.getUserById(id);
    }

    @PostMapping("/user")
    public void addUser(@RequestBody User user) {
        myService.addUser(user);
    }

    @DeleteMapping("/user/{id}")
    public void deleteUser(@PathVariable String id) {
        myService.deleteUser(id);
    }

    @GetMapping("/user/username/{username}")
    public User getByUserName(@PathVariable String username) {
        return myService.findByUserName(username);
    }

    @GetMapping("/users/password-greater-than")
    public ResponseEntity<List<User>> getUsersWithPasswordGreaterThan(@RequestParam Integer threshold) {
        List<User> users = myService.getUsersWithPasswordGreaterThan(threshold);
        return ResponseEntity.ok(users);
    }
}
