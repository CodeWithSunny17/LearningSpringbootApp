package learningSpringbootApp.understandingJPA.OneToOne.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_address_121_new")
public class UserAddress121new {

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;


    @EmbeddedId
    private UserAddress121newCK id;

    private String city;
    private String state;
    private String country;

    public UserAddress121new() {
    }
}