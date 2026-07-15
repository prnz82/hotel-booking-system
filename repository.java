import java.util.*;

class RoomDirectory {
    List<Room> roomList;

    public RoomDirectory(){
        this.roomList = new ArrayList<>();
    }

    public void addRoom(Room room){
        this.roomList.add(room);
    }

    public List<Room> getRooms(){
        return this.roomList;
    }

}