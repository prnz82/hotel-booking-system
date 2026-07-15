import java.util.*;

class BookingService {
    RoomDirectory roomDirectory;

    public BookingService(RoomDirectory roomDirectory){
        this.roomDirectory = roomDirectory;
    }

    public Booking bookRoom(List<String> reqFacilities, RoomFindingStrategy strategy, int day){
        RoomDirectory roomDirectory = this.roomDirectory;
        List<Room> availableRooms = strategy.findRooms(day,reqFacilities, roomDirectory);

        for(Room room : availableRooms){
                
                    boolean result = room.tryBook(day);
                    if(!result) continue;
                    else{
                    Booking booking = new Booking(room, day);
                    System.out.println("Booking confirmed! for room number " + room.getNum() + " on day " + day + " for " + room.getPrice());
                    return booking;
                    }
                
        }

        throw new RuntimeException("no suitable room could be found");

    }

    public void cancelBooking(Booking booking){
        Room room = booking.getRoom();
        int day = booking.getDay();
        room.removeFromSchedule(day);
        booking.cancel();
        System.out.println("Booking cancelled!");
    }
}