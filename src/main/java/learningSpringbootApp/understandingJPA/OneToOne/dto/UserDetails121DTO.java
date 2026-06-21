package learningSpringbootApp.understandingJPA.OneToOne.dto;

import learningSpringbootApp.understandingJPA.OneToOne.entity.UserDetails121;

public class UserDetails121DTO {

    private Long id;
    private String name;
    private String phone;
    private String address;

    //constructor to populate from UserDetails121 entity

    public UserDetails121DTO(UserDetails121 user) {
        this.id = user.getId();
        this.name = user.getName();
        this.phone = user.getPhone();
        System.out.println("going to query UserAddress now");
        this.address = user.getUserAddress121() != null ? user.getUserAddress121().getStreet() : null;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
