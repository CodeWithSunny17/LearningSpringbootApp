package learningSpringbootApp.understandingJPA.OneToOne.controllers;


import learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity.UserDetails;
import learningSpringbootApp.understandingJPA.OneToOne.entity.UserDetails121;
import learningSpringbootApp.understandingJPA.OneToOne.service.UserDetailsService121;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/one2one/")
public class UserController121 {

    @Autowired
    UserDetailsService121 userDetailsService121;

    /**
     * OneToOne
     */
    @PostMapping(path = "/add")
    public UserDetails121 addUser(@RequestBody UserDetails121 userDetails) {

        return userDetailsService121.saveUser(userDetails);
    }

    @PutMapping(path = "/user/{id}")
    public UserDetails121 updateUser(@PathVariable Long id, @RequestBody UserDetails121 user) {

        return userDetailsService121.updateUser(id, user);
    }

    @GetMapping(path = "/user/get/{id}")
    public UserDetails121 getUser(@PathVariable Long id) {

        return userDetailsService121.getUser(id);
    }

    @DeleteMapping(path = "/user/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

        return userDetailsService121.deleteUser(id);
    }
}
