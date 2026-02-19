import java.util.*;
public class Passenger{
    private int start_loc;
    private int destination;

    public Passenger(){
        start_loc = (int)((Math.random() +1) * 32);
        destination = (int)((Math.random() +1) * 32);
        if(destination == start_loc){
            destination = (int)((Math.random() +1) * 32);
        }
    }

    public int getStart_Loc(){
        return start_loc;

    }

    public int getDestination(){
        return destination;

    }

    public String toString(){

        return "Starting Location: " + start_loc + " Destination: " + destination;
    }


}