import java.util.ArrayList;
public class station {
    private int ID;
    private static int ID_Gen = 0;
    private ArrayList<car> cars;
    private ArrayList<Passenger> wPassengers;
    private ArrayList<Passenger> cPassengers;
    private ArrayList<car> parked;

    public station(ArrayList<Passenger> myWaiting, ArrayList<car> myCars){
        cars = myCars;
        ID = ID_Gen;
        ID_Gen ++;
        wPassengers = myWaiting;
        cPassengers = new ArrayList<Passenger>();
        parked = new ArrayList<car>();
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


    public ArrayList<car> getParked(){
        return parked;
    }
    public void removeCars(){
        for (int i = cars.size() - 1; i >= 0; i--) {
            car car = cars.get(i);
            cars.remove(car);
            

        }

    }

    public void exchange(){
        for(int i = 0; i < cars.size(); i++){
            car c = cars.get(i);
            for (int j = (c.getPassengers()).size() - 1; j >= 0; j--) {
                    Passenger p = (c.getPassengers()).get(j);
                    if(p.getDestination() == c.getCurrent_Pos()){
                        c.removePassenger(p.getID());
                        cPassengers.add(p);
                    }
                    
                }
            while(c.getPassengerAmount() < 3 && wPassengers.size() > 0){
                Passenger next = wPassengers.remove(0);
                c.addPassenger(next);
            }
        }
    }




    public void parkCar(){
     for (int i = cars.size() - 1; i >= 0; i--) {
        car c = cars.get(i);
        if(c.getDest() == c.getCurrent_Pos()){
            for (int j = (c.getPassengers()).size() - 1; j >= 0; j--) {
                Passenger p = (c.getPassengers()).get(j);
                c.removePassenger(p.getID());
                wPassengers.add(p);
                
                }
                parked.add(c);
                cars.remove(c);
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
        return "ID: " + ID + " Wating Passengers: " + wPassengers.size() + " Completed Passengers: " + cPassengers.size() + " Cars: " + cars.size();
    }

}
