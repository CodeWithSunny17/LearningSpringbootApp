//package learningSpringbootApp.understandingJPA.JpaL1andL2caching.entity;
//
//import jakarta.persistence.Embeddable;
//
//import java.io.Serializable;
//import java.util.Objects;
//
//@Embeddable
//public class UserDetails_Id implements Serializable {
//
//    private String name;
//    private String address;
//
//    public UserDetails_Id() {
//    }
//
//    public UserDetails_Id(String name, String address) {
//        this.name = name;
//        this.address = address;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//
//        if (!(o instanceof UserDetails_Id that)) return false;
//
//        return Objects.equals(name, that.name)
//                && Objects.equals(address, that.address);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(name, address);
//    }
//}