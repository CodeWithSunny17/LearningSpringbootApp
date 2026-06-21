package learningSpringbootApp.understandingJPA.OneToMany.service;


import learningSpringbootApp.understandingJPA.OneToMany.dto.UserDetailsM21DTO;
import learningSpringbootApp.understandingJPA.OneToMany.entity.UserDetailsM21;
import learningSpringbootApp.understandingJPA.OneToMany.repositoty.UserDetailsRepositoryM21;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserDetailsServiceM21 {

    @Autowired
    UserDetailsRepositoryM21 userDetailsRepositoryM21;

    public UserDetailsM21 saveUser(UserDetailsM21 user) {
        userDetailsRepositoryM21.save(user);
        return user;
    }


    public ResponseEntity<Void> deleteUser(Long id) {
        userDetailsRepositoryM21.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public UserDetailsM21DTO getUser(Long primaryKey) {

        UserDetailsM21 output = userDetailsRepositoryM21.findById(primaryKey).get();

        return output.mapToUserDTO();
    }

    public List<UserDetailsM21> getAllUsers() {

        return userDetailsRepositoryM21.findAll();
    }
}
