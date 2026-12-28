
package Hotel.Reservation.Service;

import Hotel.Reservation.Entity.Bookingdetails;
import Hotel.Reservation.Entity.Customer;
import Hotel.Reservation.Entity.Room;

import Hotel.Reservation.Repository.BookingDetailsRepository;
import Hotel.Reservation.Repository.CustomerRepository;
import Hotel.Reservation.Repository.RoomRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookingdetailsService {

    private final BookingDetailsRepository bookingDetailsRepository;
    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;

    public BookingdetailsService(
            BookingDetailsRepository bookingDetailsRepository,
            CustomerRepository customerRepository,
            RoomRepository roomRepository) {

        this.bookingDetailsRepository = bookingDetailsRepository;
        this.customerRepository = customerRepository;
        this.roomRepository = roomRepository;
    }

    // Get all bookings
    public List<Bookingdetails> getAllBookings() {
        return bookingDetailsRepository.findAll();
    }

    // Create a booking
    public Bookingdetails saveBooking(
            Bookingdetails booking,
            Integer customerId,
            Integer roomId) {

        // Step 1: Find customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Step 2: Find room
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        // Step 3: Validate booking dates
        if (booking.getCheckIn() == null ||
                booking.getCheckOut() == null ||
                !booking.getCheckIn().isBefore(booking.getCheckOut())) {

            throw new RuntimeException(
                    "Check-in date must be before check-out date!");
        }

        // Step 4: Check room availability
        boolean alreadyBooked =
                bookingDetailsRepository.existsOverlappingBooking(
                        roomId,
                        booking.getCheckIn(),
                        booking.getCheckOut()
                );

        // Step 5: Reject if room is already booked
            if (alreadyBooked) {
              throw new ResponseStatusException(
             HttpStatus.CONFLICT,
             "Room is already booked for these dates!"
        );
        }

        // Step 6: Set customer and room
        booking.setCustomer(customer);
        booking.setRoom(room);

        // Step 7: Save booking
        return bookingDetailsRepository.save(booking);
    }

    // Delete a booking
    public void deleteBooking(Integer bookingId) {
        bookingDetailsRepository.deleteById(bookingId);
    }
}
