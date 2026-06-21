package learningSpringbootApp.understandingJPA.ManyToMany.repositoty;

import learningSpringbootApp.understandingJPA.ManyToMany.entity.OrderDetailsM2M;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepositoryM2M extends JpaRepository<OrderDetailsM2M, Long> {
}
