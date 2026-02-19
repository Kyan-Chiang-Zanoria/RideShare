import java.util.ArrayList;
public class station {
    private int ID;
    private static int ID_Gen = 0;
    private ArrayList<car> cars;
    private ArrayList<Passenger> wPassengers;
    private ArrayList<Passenger> cPassengers;

    public station(){
        ID = ID_Gen;
        ID_Gen ++;
        cars = new ArrayList<car>();
        cars = new ArrayList<car>();
        wPassengers = new ArrayList<Passenger>();
        cPassengers = new ArrayList<Passenger>();
    }


    public int getID(){
        return ID;
    }

    public ArrayList<car> getCars(){
        return cars;
    }

    public ArrayList<Passenger> getWPassengers(){
        return wPassengers;
    }

    public ArrayList<Passenger> getCPassengers(){
        return cPassengers;
    }




}
