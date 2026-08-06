package E_commerce.Amazon.Repository;

import E_commerce.Amazon.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepo extends JpaRepository<CartItem,Long> {
}
