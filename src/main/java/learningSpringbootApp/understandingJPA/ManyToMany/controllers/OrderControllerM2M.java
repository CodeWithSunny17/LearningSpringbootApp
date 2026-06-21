package learningSpringbootApp.understandingJPA.ManyToMany.controllers;


import learningSpringbootApp.understandingJPA.ManyToMany.dto.UserDetailsM2mDTO;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.OrderDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.UserDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.service.OrderServiceM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.service.UserDetailsServiceM2M;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/many2many/order/")
public class OrderControllerM2M {


    @Autowired
    OrderServiceM2M orderServiceM2M;


    @PostMapping(path = "/add")
    public OrderDetailsM2M addUser(@RequestBody OrderDetailsM2M order) {

        return orderServiceM2M.makeOrder(order);
    }

    @GetMapping(path = "/get/{id}")
    public OrderDetailsM2M getUser(@PathVariable Long id) {

        return orderServiceM2M.getOrder(id);
    }

}
