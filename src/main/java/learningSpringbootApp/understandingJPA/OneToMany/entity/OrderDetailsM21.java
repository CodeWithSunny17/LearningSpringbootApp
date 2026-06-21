package learningSpringbootApp.understandingJPA.OneToMany.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Table(name = "order_details_M21")
@Entity
public class OrderDetailsM21 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productName;

}
