import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.*;

enum RoomType {
    STANDARD, 
    PREMIUM, 
    DELUXE, 
};

class Room {
    private RoomType type;
    private List<String> facilities;
    private Set<Integer> schedule;
    private int roomNumber;
    private ReentrantLock lock;
    private int price;

    public Room(RoomType type, int num, int price){
        this.type = type;
        this.roomNumber = num;
        this.facilities = new ArrayList<>();
        // normal hashset/treeset aren't thread safe
        this.schedule = ConcurrentHashMap.newKeySet();
        this.lock = new ReentrantLock();
        this.price = price;
    }

    public int getNum(){
        return this.roomNumber;
    }
    
    public void addFacility(String fac){
        facilities.add(fac);
    }

    public void removeFromSchedule(int day){
        this.lock.lock();
        try{
        this.schedule.remove(day);
        }
        finally{
            this.lock.unlock();
        }
    }

    public List<String> getFacilities(){
        return this.facilities;
    }

    public int getPrice(){
        return this.price;
    }

    public boolean checkAvailability(int day){
        return !this.schedule.contains(day);
    }

    public boolean tryBook(int day){
        this.lock.lock();
            try{
                if(this.schedule.contains(day)) return false;
                else{
                    this.schedule.add(day);
                    return true;
                }
            }
            finally{
                this.lock.unlock();
            }
    }

}

class Booking {
    private Room room;
    private int day;
    private boolean cancelled;

    public Booking(Room room, int day){
        this.room = room;
        this.day = day;
        this.cancelled = false;
    }

    public Room getRoom(){
        return this.room;
    }

    public int getDay(){
        return this.day;
    }

    public void cancel(){
        this.cancelled = true;
    }
}