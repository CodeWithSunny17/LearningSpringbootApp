package learningSpringbootApp.understandingJPA.OneToOne.entity;

import jakarta.persistence.*;
import learningSpringbootApp.understandingJPA.OneToOne.dto.UserDetails121DTO;

@Entity
@Table(name = "user_details_121")
public class UserDetails121 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phone;


    //here if we do FetchType.LAZY then we will get error in get api
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
//    @JsonIgnore   This will ignore the child data while sending the response on get APIs
    private UserAddress121 userAddress121;


    /// /when we want to have 121 relation with composite key
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumns({
//            @JoinColumn(name = "address_street", referencedColumnName = "street"),
//            @JoinColumn(name = "address_pincode", referencedColumnName = "pincode"),
//    })
//    private UserAddress121new userAddress121new;

    // constructors
    public UserDetails121() {
    }

    //functions
    public UserDetails121DTO toDTO() {
        return new UserDetails121DTO(this); //here this means UserDetails121 itself
    }


    // getters and setters


    public Long getId() {
        return id;
    }

//    public void setId(Long id) {
//        this.id = id;
//    }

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

    public UserAddress121 getUserAddress121() {
        return userAddress121;
    }

    public void setUserAddress121(UserAddress121 userAddress121) {
        this.userAddress121 = userAddress121;
    }
}
