package learningSpringbootApp.understandingJPA.OneToOne.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_address_121")
public class UserAddress121 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @EmbeddedId
//    public UserAddress121_CK userAddressCK;     //composite key id

    private String street;
    private String city;
    private String state;
    private String country;
    private String pincode;

    //constructors

    public UserAddress121() {
    }

    //getters and setters
    public Long getId() {
        return id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

}
