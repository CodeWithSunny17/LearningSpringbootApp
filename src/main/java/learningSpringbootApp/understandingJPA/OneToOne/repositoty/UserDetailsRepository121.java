package learningSpringbootApp.understandingJPA.OneToOne.repositoty;

import learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity.UserDetails;
import learningSpringbootApp.understandingJPA.OneToOne.entity.UserDetails121;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepository121 extends JpaRepository<UserDetails121, Long> {

}
