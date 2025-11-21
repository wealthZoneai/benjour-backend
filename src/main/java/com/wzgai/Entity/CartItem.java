package com.wzgai.Entity;
 
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
 
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItem {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private Integer quantity;
 
    private BigDecimal price;
 
    @ManyToOne
    @JoinColumn(name = "menu_item_id")
    private MenuItem menuItem;
 
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;
 
    public BigDecimal getSubTotal() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
 
 