package learningSpringbootApp.understandingJPA.ManyToMany.repositoty;

import learningSpringbootApp.understandingJPA.ManyToMany.entity.UserDetailsM2M;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepositoryM2M extends JpaRepository<UserDetailsM2M, Long> {

}
