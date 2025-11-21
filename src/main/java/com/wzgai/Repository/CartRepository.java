package com.wzgai.Repository;
 
import com.wzgai.Entity.Cart;
import com.wzgai.Entity.Customer;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import java.util.Optional;
 
public interface CartRepository extends JpaRepository<Cart, Long> {
	
	Optional<Cart> findByCustomerId(Customer customer);
 
}
 
 