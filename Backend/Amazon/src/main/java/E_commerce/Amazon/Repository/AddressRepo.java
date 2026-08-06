package E_commerce.Amazon.Repository;

import E_commerce.Amazon.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo  extends JpaRepository<Address,Long> {
}
