package learningSpringbootApp.understandingJPA.OneToMany.entity;

import jakarta.persistence.*;
import learningSpringbootApp.understandingJPA.OneToMany.dto.UserDetailsM21DTO;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "user_details_M21")
public class UserDetailsM21 {

    // getters and setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String name;
    private String phone;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = false) //orphanRemoval - study from notes about this
    @JoinColumn(name = "user_id_fk", referencedColumnName = "userId")
    //referencedColumnName should match with the id of this entity
    private List<OrderDetailsM21> orderDetailsM21List = new ArrayList<>();


    //constructors
    public UserDetailsM21() {
    }

    //functions
    public UserDetailsM21DTO mapToUserDTO() {
        return new UserDetailsM21DTO(this);
    }

}
