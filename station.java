import java.util.ArrayList;
public class station {
    private int ID;
    private static int ID_Gen = 0;
    private ArrayList<car> cars;
    private ArrayList<Passenger> wPassengers;
    private ArrayList<Passenger> cPassengers;

    public station(ArrayList<Passenger> myWaiting, ArrayList<car> cars){
        ID = ID_Gen;
        ID_Gen ++;
        wPassengers = myWaiting;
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

    public void removeCars(){
        for(int i = 0; i < cars.size(); i++){
            car car = cars.get(i);
            cars.remove(car);

        }

    }

    public void exchange(){
        for(int i = 0; i < cars.size(); i++){
            car c = cars.get(i);
            for(int j = 0; j < (c.getPassengers()).size(); j++){
                    Passenger p = (c.getPassengers()).get(j);
                    if(p.getDestination() == c.getCurrent_Pos()){
                        c.removePassenger(p.getID());
                        cPassengers.add(p);
                    }
                }
            if(c.getPassengerAmount() < 3){
                c.addPassenger(wPassengers.get(0));
                wPassengers.remove(wPassengers.get(0));   
            }
        }
    }

    public void parkCar(){
     for(int i = 0; i < cars.size(); i++){
        car c = cars.get(i);
        if(c.getDest() == c.getCurrent_Pos()){
            for(int j = 0; j < (c.getPassengers()).size(); j++){
                Passenger p = (c.getPassengers()).get(j);
                c.removePassenger(p.getID());
                wPassengers.add(p);
                }
            }
        }
    }

    
    public void addCar(car myCar){
        cars.add(myCar);
    }

    public void removeCar(car myCar){
        cars.remove(myCar);
    }


    public String printWPassengers(){
        String PassengerConstructor = "";
        for(int i = 0; i < wPassengers.size(); i ++){
            Passenger myPassenger = wPassengers.get(i);
            PassengerConstructor += myPassenger.toString() + " ";
        }
        return PassengerConstructor;
    }

    public String printCPassengers(){
        String PassengerConstructor = "";
        for(int i = 0; i < cPassengers.size(); i ++){
            Passenger myPassenger = cPassengers.get(i);
            PassengerConstructor += myPassenger.toString() + " ";
        }
        return PassengerConstructor;
    }

    public String printCars(){
        String PassengerConstructor = "";
        for(int i = 0; i < cars.size(); i ++){
            car myCar = cars.get(i);
            PassengerConstructor += myCar.toString() + " ";
        }
        return PassengerConstructor;
    }

    public String toString(){
        return "ID: " + ID + " Wating Passengers: " + printWPassengers() + " Completed Passengers: " + printCPassengers() + " Cars: " + printCars();
    }

}
