package learningSpringbootApp.understandingJPA.JpaL1andL2caching.controllers;


import learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity.UserDetails;
import learningSpringbootApp.understandingJPA.JpaL1andL2caching.service.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/")
public class UserController {

    @Autowired
    UserDetailsService userDetailsService;

    /**
     * Second level caching
     */
    @PostMapping(path = "/add")
    public UserDetails addUser(@RequestBody UserDetails userDetails) {

        return userDetailsService.saveUser(userDetails);
    }

    @GetMapping(path = "/user/{id}")
    public UserDetails getUser() {

        return userDetailsService.findById(1L);
    }

    /////////*********/////////

    /**
     * Understanding JPA
     */
    @GetMapping(path = "/test-jpa")
    public List<UserDetails> getUsers() {

        UserDetails user = new UserDetails("abc", "abc@mail.com");

        userDetailsService.saveUser(user);

        return userDetailsService.getAllUsers();
    }

    @GetMapping(path = "/test-jpa1")
    public UserDetails getUser1() {

        UserDetails user = new UserDetails("abc", "abc@mail.com");

        userDetailsService.saveUser(user);

        return userDetailsService.findById(1L);
    }

    @GetMapping(path = "/read-jpa")
    public UserDetails getUser2() {

        UserDetails user = new UserDetails("abc", "abc@mail.com");

        userDetailsService.findById(1L);

        return userDetailsService.findById(1L);
    }
}
