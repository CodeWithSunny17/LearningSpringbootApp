package learningSpringbootApp.understandingJPA.JpaL1andL2caching.repositoty;

import learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepository extends JpaRepository<UserDetails, Long> {

}
//public interface UserDetailsRepository
//        extends JpaRepository<UserDetails_, UserDetails_Id> {
//}
