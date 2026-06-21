package learningSpringbootApp.understandingJPA.ManyToMany.repositoty;

import learningSpringbootApp.understandingJPA.ManyToMany.entity.ProductDetailsM2M;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositoryM2M extends JpaRepository<ProductDetailsM2M, Long> {
}
