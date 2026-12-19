
package Hotel.Reservation.Repository;

import Hotel.Reservation.Entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> {
     
}

