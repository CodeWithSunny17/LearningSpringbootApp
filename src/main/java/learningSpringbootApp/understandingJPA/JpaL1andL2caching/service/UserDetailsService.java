package learningSpringbootApp.understandingJPA.JpaL1andL2caching.service;


import learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity.UserDetails;
import learningSpringbootApp.understandingJPA.JpaL1andL2caching.repositoty.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsService {

    @Autowired
    UserDetailsRepository userDetailsRepository;

    public UserDetails saveUser(UserDetails user) {
        userDetailsRepository.save(user);
        return user;
    }

    public UserDetails getUser(Long primaryKey) {

        return userDetailsRepository.findById(primaryKey).get();
    }

    public List<UserDetails> getAllUsers() {

        return userDetailsRepository.findAll();
    }

    public UserDetails findById(Long id) {
        return userDetailsRepository.findById(id).get();
    }
}
