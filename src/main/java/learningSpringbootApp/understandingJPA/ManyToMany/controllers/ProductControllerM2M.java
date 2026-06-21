package learningSpringbootApp.understandingJPA.ManyToMany.controllers;

import learningSpringbootApp.understandingJPA.ManyToMany.entity.ProductDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.UserDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.service.ProductServiceM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.service.UserDetailsServiceM2M;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/api/many2many/product/")
public class ProductControllerM2M {

    @Autowired
    ProductServiceM2M productServiceM2M;


    @PostMapping(path = "/add")
    public ProductDetailsM2M addUser(@RequestBody ProductDetailsM2M product) {

        return productServiceM2M.insertProduct(product);
    }

}
