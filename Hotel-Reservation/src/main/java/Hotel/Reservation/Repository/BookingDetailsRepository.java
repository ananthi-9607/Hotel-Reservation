
package Hotel.Reservation.Repository;

import Hotel.Reservation.Entity.Bookingdetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface BookingDetailsRepository extends JpaRepository<Bookingdetails, Integer> {

    @Query("""
        SELECT COUNT(b) > 0
        FROM Bookingdetails b
        WHERE b.room.roomId = :roomId
        AND b.checkIn < :checkOut
        AND b.checkOut > :checkIn
    """)
    boolean existsOverlappingBooking(
        @Param("roomId") Integer roomId,
        @Param("checkIn") LocalDate checkIn,
        @Param("checkOut") LocalDate checkOut
    );
}
