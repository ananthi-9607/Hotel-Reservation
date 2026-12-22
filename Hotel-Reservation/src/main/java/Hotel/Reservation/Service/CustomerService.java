
package Hotel.Reservation.Service;

import Hotel.Reservation.Entity.Customer;
import Hotel.Reservation.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public Customer saveCustomer(Customer customer) {
    return customerRepository.save(customer);
    }
    public void deleteCustomer(Integer customerId) {
    customerRepository.deleteById(customerId);
    }
    public Customer updateCustomer(Integer customerId, Customer updatedCustomer) {

    Customer existingCustomer = customerRepository.findById(customerId)
            .orElseThrow(() -> new RuntimeException("Customer not found"));

    existingCustomer.setCustomerName(updatedCustomer.getCustomerName());
    existingCustomer.setPhone(updatedCustomer.getPhone());
    existingCustomer.setEmail(updatedCustomer.getEmail());

    return customerRepository.save(existingCustomer);
}
    
}

