package learningSpringbootApp.understandingJPA.ManyToMany.controllers;


import learningSpringbootApp.understandingJPA.ManyToMany.dto.UserDetailsM2mDTO;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.UserDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.service.UserDetailsServiceM2M;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/many2many/")
public class UserControllerM2M {

    @Autowired
    UserDetailsServiceM2M userDetailsServiceM2M;

    /**
     * OneToOne
     */
    @PostMapping(path = "/user/add")
    public UserDetailsM2M addUser(@RequestBody UserDetailsM2M userDetails) {

        return userDetailsServiceM2M.saveUser(userDetails);
    }

    @GetMapping(path = "/user/get/{id}")
    public UserDetailsM2mDTO getUser(@PathVariable Long id) {

        return userDetailsServiceM2M.getUser(id);
    }

    @DeleteMapping(path = "/user/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

        return userDetailsServiceM2M.deleteUser(id);
    }
}
