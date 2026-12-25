
package Hotel.Reservation.Controller;

import Hotel.Reservation.Entity.BookingRequest;
import Hotel.Reservation.Entity.Bookingdetails;
import Hotel.Reservation.Service.BookingdetailsService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingDetailsController {

    private final BookingdetailsService bookingDetailsService;

    public BookingDetailsController(BookingdetailsService bookingDetailsService) {
        this.bookingDetailsService = bookingDetailsService;
    }

    // Get all bookings
    @GetMapping
    public List<Bookingdetails> getAllBookings() {
        return bookingDetailsService.getAllBookings();
    }

    // Add a new booking
    
@PostMapping
public Bookingdetails addBooking(@RequestBody BookingRequest request) {

    Bookingdetails booking = new Bookingdetails();

    booking.setBookingId(request.getBookingId());
    booking.setBookingDate(request.getBookingDate());
    booking.setCheckIn(request.getCheckIn());
    booking.setCheckOut(request.getCheckOut());

    return bookingDetailsService.saveBooking(
            booking,
            request.getCustomerId(),
            request.getRoomId()
    );
}
    // Delete a booking
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Integer id) {
        bookingDetailsService.deleteBooking(id);
        return "Booking deleted successfully";
    }
}
