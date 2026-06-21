package learningSpringbootApp.understandingJPA.ManyToMany.service;

import learningSpringbootApp.understandingJPA.ManyToMany.entity.ProductDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.repositoty.ProductRepositoryM2M;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProductServiceM2M {


    @Autowired
    ProductRepositoryM2M productRepositoryM2M;

    public ProductDetailsM2M getProduct(Long id) {
        return productRepositoryM2M.findById(id).get();
    }

    public ProductDetailsM2M insertProduct(ProductDetailsM2M order) {
        return productRepositoryM2M.save(order);
    }
}
