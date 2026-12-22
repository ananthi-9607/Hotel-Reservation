
package Hotel.Reservation.Controller;

import Hotel.Reservation.Entity.Customer;
import Hotel.Reservation.Service.CustomerService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Integer id) {
    customerService.deleteCustomer(id);
    return "Customer deleted successfully";
    }
    @PutMapping("/{id}")
        public Customer updateCustomer(
        @PathVariable Integer id,
        @RequestBody Customer customer) {

    return customerService.updateCustomer(id, customer);
}
}
