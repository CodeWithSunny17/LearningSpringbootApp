package learningSpringbootApp.understandingJPA.OneToOne.entity;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class UserAddress121newCK implements Serializable {

    private String street;
    private String pincode;

    public UserAddress121newCK() {
    }
}
