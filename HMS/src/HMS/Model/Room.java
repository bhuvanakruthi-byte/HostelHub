package HMS.Model;

public class Room {

    private String floor;
    private String number;

    private int capacity = 3;   // each room can hold 3 students
    private int occupied = 0;

    public Room(String floor,String number){

        this.floor = floor;
        this.number = number;
    }

    public String getRoomId(){

        return floor + number;
    }

    public boolean isAvailable(){

        return occupied < capacity;
    }

    public void allot(){

        if(occupied < capacity)
            occupied++;
    }

    public void release(){

        if(occupied > 0)
            occupied--;
    }

    public String display(){

        return getRoomId() + " | Beds: " + occupied + "/" + capacity;
    }
}