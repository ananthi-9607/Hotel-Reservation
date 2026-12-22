
package Hotel.Reservation.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;

import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @Column(name = "customer_id")
    private Integer customerId;

    @Column(name = "customer_name", length = 30)
    private String customerName;

    @Column(name = "phone", length = 25)
    private String phone;

    @Column(name = "email", length = 35)
    private String email;

    @OneToMany(mappedBy = "customer")
    private List<Bookingdetails> bookings = new ArrayList<>();

    public Customer() {
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Bookingdetails> getBookings() {
        return bookings;
    }

    public void setBookings(List<Bookingdetails> bookings) {
        this.bookings = bookings;
    }
}
