package learningSpringbootApp.understandingJPA.OneToMany.dto;

import learningSpringbootApp.understandingJPA.OneToMany.entity.OrderDetailsM21;
import learningSpringbootApp.understandingJPA.OneToMany.entity.UserDetailsM21;

import java.util.List;

public class UserDetailsM21DTO {

    private Long id;
    private String name;
    private String phone;
    private List<OrderDetailsM21> orderDetailsM21List;

    //constructor to populate from UserDetails121 entity

    public UserDetailsM21DTO(UserDetailsM21 user) {
        this.id = user.getUserId();
        this.name = user.getName();
        this.phone = user.getPhone();
        System.out.println("going to query usersOrders now");
        this.orderDetailsM21List = user.getOrderDetailsM21List();
    }

    //getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<OrderDetailsM21> getOrderDetailsM21List() {
        return orderDetailsM21List;
    }

    public void setOrderDetailsM21List(List<OrderDetailsM21> orderDetailsM21List) {
        this.orderDetailsM21List = orderDetailsM21List;
    }
}
