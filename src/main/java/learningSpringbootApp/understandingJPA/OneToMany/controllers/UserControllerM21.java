package learningSpringbootApp.understandingJPA.OneToMany.controllers;


import learningSpringbootApp.understandingJPA.OneToMany.dto.UserDetailsM21DTO;
import learningSpringbootApp.understandingJPA.OneToMany.entity.UserDetailsM21;
import learningSpringbootApp.understandingJPA.OneToMany.service.UserDetailsServiceM21;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/many2one/")
public class UserControllerM21 {

    @Autowired
    UserDetailsServiceM21 userDetailsServiceM21;

    /**
     * OneToOne
     */
    @PostMapping(path = "/user/add")
    public UserDetailsM21 addUser(@RequestBody UserDetailsM21 userDetails) {

        return userDetailsServiceM21.saveUser(userDetails);
    }

    @GetMapping(path = "/user/get/{id}")
    public UserDetailsM21DTO getUser(@PathVariable Long id) {

        return userDetailsServiceM21.getUser(id);
    }

    @DeleteMapping(path = "/user/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

        return userDetailsServiceM21.deleteUser(id);
    }
}
