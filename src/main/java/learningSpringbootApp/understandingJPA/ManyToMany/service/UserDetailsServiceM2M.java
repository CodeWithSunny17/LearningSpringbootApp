package learningSpringbootApp.understandingJPA.ManyToMany.service;


import learningSpringbootApp.understandingJPA.ManyToMany.dto.UserDetailsM2mDTO;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.UserDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.repositoty.UserDetailsRepositoryM2M;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceM2M {

    @Autowired
    UserDetailsRepositoryM2M userDetailsRepositoryM2M;

    public UserDetailsM2M saveUser(UserDetailsM2M user) {
        userDetailsRepositoryM2M.save(user);
        return user;
    }


    public ResponseEntity<Void> deleteUser(Long id) {
        userDetailsRepositoryM2M.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public UserDetailsM2mDTO getUser(Long primaryKey) {

        UserDetailsM2M output = userDetailsRepositoryM2M.findById(primaryKey).get();

        return output.mapToUserDTO();
    }

    public List<UserDetailsM2M> getAllUsers() {

        return userDetailsRepositoryM2M.findAll();
    }
}
