
package Hotel.Reservation.Repository;

import Hotel.Reservation.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Integer> {

}
