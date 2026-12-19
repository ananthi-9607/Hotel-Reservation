
package Hotel.Reservation.Service;

import Hotel.Reservation.Entity.Payment;
import Hotel.Reservation.Repository.PaymentRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Get all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Add a new payment
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    // Delete payment
    public void deletePayment(Integer paymentId) {
        paymentRepository.deleteById(paymentId);
    }
}
