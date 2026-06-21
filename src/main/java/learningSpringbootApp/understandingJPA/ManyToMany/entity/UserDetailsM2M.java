package learningSpringbootApp.understandingJPA.ManyToMany.entity;

import jakarta.persistence.*;
import learningSpringbootApp.understandingJPA.ManyToMany.dto.UserDetailsM2mDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "user_details_M2M")
public class UserDetailsM2M {

    // getters and setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String name;
    private String phone;


    //constructors
    public UserDetailsM2M() {
    }

    //functions
    public UserDetailsM2mDTO mapToUserDTO() {
        return new UserDetailsM2mDTO(this);
    }

}
