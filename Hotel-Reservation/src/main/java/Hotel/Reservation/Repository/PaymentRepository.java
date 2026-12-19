
package Hotel.Reservation.Repository;

import Hotel.Reservation.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

}
