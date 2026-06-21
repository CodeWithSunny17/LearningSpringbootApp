package learningSpringbootApp.understandingJPA.ManyToMany.dto;

import learningSpringbootApp.understandingJPA.ManyToMany.entity.OrderDetailsM2M;
import learningSpringbootApp.understandingJPA.ManyToMany.entity.UserDetailsM2M;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDetailsM2mDTO {


    private Long id;
    private String name;
    private String phone;

    //constructor to populate from UserDetails121 entity

    public UserDetailsM2mDTO(UserDetailsM2M user) {
        this.id = user.getUserId();
        this.name = user.getName();
        this.phone = user.getPhone();
        System.out.println("going to query usersOrders now");
    }
}
