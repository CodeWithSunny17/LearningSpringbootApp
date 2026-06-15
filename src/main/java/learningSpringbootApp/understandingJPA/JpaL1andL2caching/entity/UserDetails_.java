//package learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity;
//
//import jakarta.persistence.*;
//
//
//@Table(name = "user_details_")
//@Entity
/// /@IdClass(UserDetails_Id.class)
//public class UserDetails_ {
//
//    @EmbeddedId
//    UserDetails_Id userDetails_id;
//
////    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "unique_user_seq")
//    /// /    @GeneratedValue(strategy = GenerationType.SEQUENCE)
//    /// /    @GeneratedValue(strategy = GenerationType.TABLE)
////    @SequenceGenerator(name = "unique_user_seq", sequenceName = "db_seq_name", initialValue = 100, allocationSize = 5)
////    private Long id;
//
////    private String name;
////
////    private String address;
//
//    private String phone;
//
//    // constructors
//    public UserDetails_() {
//    }
//
//    //getters and setters
//    public UserDetails_Id getUserDetails_id() {
//        return userDetails_id;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setUserDetails_id(UserDetails_Id userDetails_id) {
//        this.userDetails_id = userDetails_id;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//}
