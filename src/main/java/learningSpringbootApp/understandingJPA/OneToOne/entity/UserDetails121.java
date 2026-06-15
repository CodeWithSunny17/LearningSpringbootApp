package learningSpringbootApp.understandingJPA.OneToOne.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_details_121")
public class UserDetails121 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phone;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private UserAddress121 userAddress121;


//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumns({
//            @JoinColumn(name = "address_street", referencedColumnName = "street"),
//            @JoinColumn(name = "address_pincode", referencedColumnName = "pincode"),
//    })
//    private UserAddress121new userAddress121new;

    // constructors
    public UserDetails121() {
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
