import java.util.*;

interface RoomFindingStrategy {
    public List<Room> findRooms(int day, List<String> requirements, RoomDirectory roomDirectory);
}

class FirstRoomFinding implements RoomFindingStrategy {
    public FirstRoomFinding(){}

    @Override
    public List<Room> findRooms(int day, List<String> requirements, RoomDirectory roomDirectory){
        List<Room> temp = new ArrayList<>();
        List<Room> rooms = roomDirectory.getRooms();

        for(Room room : rooms){
            if(room.checkAvailability(day) && room.getFacilities().containsAll(requirements)) temp.add(room);
        }

        return temp;
    }

}

class CheapestRoomFinding implements RoomFindingStrategy {
    public CheapestRoomFinding(){

    }

    @Override
    public List<Room> findRooms(int day, List<String> requirements, RoomDirectory roomDirectory){
        List<Room> temp = new ArrayList<>();
        List<Room> rooms = roomDirectory.getRooms();

        for(Room room : rooms){
            if(room.checkAvailability(day) && room.getFacilities().containsAll(requirements)) temp.add(room);
        }

        temp.sort((r1, r2) -> Integer.compare(r1.getPrice(), r2.getPrice()));

        return temp;
    }

}