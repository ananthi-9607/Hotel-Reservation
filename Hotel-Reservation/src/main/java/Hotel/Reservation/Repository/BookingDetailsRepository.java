
package Hotel.Reservation.Repository;

import Hotel.Reservation.Entity.Bookingdetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingDetailsRepository extends JpaRepository<Bookingdetails, Integer> {

}
