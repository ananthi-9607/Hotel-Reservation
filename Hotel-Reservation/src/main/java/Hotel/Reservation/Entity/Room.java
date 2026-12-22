
package Hotel.Reservation.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import java.util.List;
import java.util.ArrayList;
import Hotel.Reservation.Entity.Bookingdetails;

@Entity
@Table(name = "rooms")
public class Room {
    @OneToMany(mappedBy = "room")
    private List<Bookingdetails> bookings = new ArrayList<>();
    @Id
    @Column(name = "room_id")
    private Integer roomId;

    @Column(name = "room_type", length = 30)
    private String roomType;

    @Column(name = "Available", length = 20)
    private String available;

    @Column(name = "Price_per_night")
    private Integer pricePerNight;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "room_no")
    private Integer roomNo;

    public Room() {
    }

    public Integer getRoomId() {
        return roomId;
    }

    public void setRoomId(Integer roomId) {
        this.roomId = roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getAvailable() {
        return available;
    }

    public void setAvailable(String available) {
        this.available = available;
    }

    public Integer getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Integer pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(Integer roomNo) {
        this.roomNo = roomNo;
    }
}
