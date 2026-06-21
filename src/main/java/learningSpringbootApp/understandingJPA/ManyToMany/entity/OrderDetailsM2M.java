package learningSpringbootApp.understandingJPA.ManyToMany.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Table(name = "order_details_M2M")
@Entity
public class OrderDetailsM2M {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "order_product", // new join column name
            joinColumns = @JoinColumn(name = "order_id"), // FK of order table
            inverseJoinColumns = @JoinColumn(name = "product_id") // FK of product table
    )
    private List<ProductDetailsM2M> productDetailsM2MList = new ArrayList<>();

}
