package E_commerce.Amazon.Repository;

import E_commerce.Amazon.entity.Order;
import E_commerce.Amazon.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepo extends JpaRepository<OrderItem,Long> {

}
