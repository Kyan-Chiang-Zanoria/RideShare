import java.util.ArrayList;
public class car {
    private int start_loc;
    private int dest;
    private int current_pos;
    private ArrayList<Passenger> passengers;

    public car(){
        start_loc = (int)((Math.random()) * 31);
        current_pos = start_loc;
        dest = (int)((Math.random()) * 31);
        passengers = new ArrayList<Passenger>();
    }

    public int getStart_Loc(){
        return start_loc;
    }
    
    public int getDest(){
        return dest;
    }

    public int getCurrent_Pos(){
        return current_pos;
    }

    public ArrayList<Passenger> getPassengers(){
        return passengers;
    }

    public int getPassengerAmount(){
        return passengers.size();
    }

    
    public void addPassenger(Passenger s){
        passengers.add(s);
    }

    public String printPassengers(){
        String PassengerConstructor = "";
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger myPassenger = passengers.get(i);
            PassengerConstructor += myPassenger.toString() + " ";
     

        }
        return PassengerConstructor;
    }

    public void removePassenger(int myID){
        for(int i = passengers.size() - 1; i >= 0; i--){
            Passenger s = passengers.get(i);
            if(s.getID() == myID){
                passengers.remove(s);
            }
        }
    }

    public void move(){
        if(dest > current_pos){
            current_pos++;
        }else if(dest<current_pos){
            current_pos--;
        }
    }

    public String toString(){
        return "Starting Location: " + start_loc + " Destination: " + dest + " Current Position: " + current_pos+ " Passengers: " + printPassengers();
    }


}
