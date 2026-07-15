import java.util.*;

class Driver {
    public static void main(String[] args){
        RoomDirectory rd = new RoomDirectory();
        Room room = new Room(RoomType.STANDARD, 1, 1000);
        rd.addRoom(room);
        BookingService bs = new BookingService(rd);
        room.addFacility("AC");
        room.addFacility("Wifi");
        Room room2 = new Room(RoomType.PREMIUM, 2, 1200);
        rd.addRoom(room2);
        room2.addFacility("AC");
        room2.addFacility("Wifi");
        room2.addFacility("Fridge");

        List<String> reqs = new ArrayList<>();
        reqs.add("AC");
        reqs.add("Wifi");

        RoomFindingStrategy s = new CheapestRoomFinding();

        Booking booking = bs.bookRoom(reqs, s, 5);

        bs.cancelBooking(booking);

    }
}