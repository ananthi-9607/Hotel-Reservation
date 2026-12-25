
package Hotel.Reservation.Service;

import Hotel.Reservation.Entity.Bookingdetails;
import Hotel.Reservation.Entity.Customer;
import Hotel.Reservation.Entity.Room;

import Hotel.Reservation.Repository.BookingDetailsRepository;
import Hotel.Reservation.Repository.CustomerRepository;
import Hotel.Reservation.Repository.RoomRepository;

import org.springframework.stereotype.Service;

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

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        booking.setCustomer(customer);
        booking.setRoom(room);

        return bookingDetailsRepository.save(booking);
    }

    // Delete a booking
    public void deleteBooking(Integer bookingId) {
        bookingDetailsRepository.deleteById(bookingId);
    }
}
