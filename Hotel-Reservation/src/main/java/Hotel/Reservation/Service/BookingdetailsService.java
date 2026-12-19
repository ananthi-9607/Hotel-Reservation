
package Hotel.Reservation.Service;

import Hotel.Reservation.Entity.Bookingdetails;
import Hotel.Reservation.Repository.BookingDetailsRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingdetailsService {

    private final BookingDetailsRepository bookingDetailsRepository;

    public BookingdetailsService(BookingDetailsRepository bookingDetailsRepository) {
        this.bookingDetailsRepository = bookingDetailsRepository;
    }

    // Get all bookings
    public List<Bookingdetails> getAllBookings() {
        return bookingDetailsRepository.findAll();
    }

    // Add a new booking
    public Bookingdetails saveBooking(Bookingdetails bookingDetails) {
        return bookingDetailsRepository.save(bookingDetails);
    }

    // Delete a booking
    public void deleteBooking(Integer bookingId) {
        bookingDetailsRepository.deleteById(bookingId);
    }
}
