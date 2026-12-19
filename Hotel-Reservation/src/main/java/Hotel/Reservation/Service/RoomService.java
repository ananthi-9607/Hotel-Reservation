package Hotel.Reservation.Service;

import Hotel.Reservation.Entity.Room;
import Hotel.Reservation.Repository.RoomRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Get all rooms
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // Add a new room
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    // Delete a room
    public void deleteRoom(Integer roomId) {
        roomRepository.deleteById(roomId);
    }
}
