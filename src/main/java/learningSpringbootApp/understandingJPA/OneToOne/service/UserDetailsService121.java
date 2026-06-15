package learningSpringbootApp.understandingJPA.OneToOne.service;


import learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity.UserDetails;
import learningSpringbootApp.understandingJPA.JpaL1andL2caching.repositoty.UserDetailsRepository;
import learningSpringbootApp.understandingJPA.OneToOne.entity.UserDetails121;
import learningSpringbootApp.understandingJPA.OneToOne.repositoty.UserDetailsRepository121;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserDetailsService121 {

    @Autowired
    UserDetailsRepository121 userDetailsRepository;

    public UserDetails121 saveUser(UserDetails121 user) {
        userDetailsRepository.save(user);
        return user;
    }

    public UserDetails121 updateUser(Long id, UserDetails121 user) {

        Optional<UserDetails121> existingOpt =
                userDetailsRepository.findById(id);

        if (existingOpt.isPresent()) {

            UserDetails121 existing = existingOpt.get();

            existing.setName(user.getName());
            existing.setPhone(user.getPhone());
            existing.setUserAddress121(user.getUserAddress121());

            return userDetailsRepository.save(existing);
        }

        throw new RuntimeException("User not found");
    }

    public ResponseEntity<Void> deleteUser(Long id) {
        userDetailsRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    public UserDetails121 getUser(Long primaryKey) {

        return userDetailsRepository.findById(primaryKey).get();
    }

    public List<UserDetails121> getAllUsers() {

        return userDetailsRepository.findAll();
    }

    public UserDetails121 findById(Long id) {
        return userDetailsRepository.findById(id).get();
    }
}
