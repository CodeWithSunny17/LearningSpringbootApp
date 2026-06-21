package learningSpringbootApp.understandingJPA.OneToMany.repositoty;

import learningSpringbootApp.understandingJPA.OneToMany.entity.UserDetailsM21;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepositoryM21 extends JpaRepository<UserDetailsM21, Long> {

}
