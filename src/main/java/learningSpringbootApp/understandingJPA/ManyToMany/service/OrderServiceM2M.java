package learningSpringbootApp.understandingJPA.ManyToMany.service;


import learningSpringbootApp.understandingJPA.ManyToMany.entity.OrderDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.ProductDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.repositoty.OrderRepositoryM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.repositoty.ProductRepositoryM2M;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceM2M {

    @Autowired
    OrderRepositoryM2M orderRepositoryM2M;
    @Autowired
    ProductRepositoryM2M productServiceM2M;

    public OrderDetailsM2M getOrder(Long id) {
        return orderRepositoryM2M.findById(id).get();
    }

    public OrderDetailsM2M makeOrder(OrderDetailsM2M order) {

        List<ProductDetailsM2M> managedProducts = order.getProductDetailsM2MList().stream()
                .map(product -> productServiceM2M.findById(product.getProductId()).get()).toList();

        order.setProductDetailsM2MList(managedProducts);
        return orderRepositoryM2M.save(order);
    }

}
