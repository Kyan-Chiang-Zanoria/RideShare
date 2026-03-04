import java.util.ArrayList;
public class manager {
    private ArrayList<station> stations;
    private ArrayList<car> allCars;
    private ArrayList<Passenger> allPass;
  
    

    public manager(int myCarNum){
        stations = new ArrayList<station>();
        allCars = new ArrayList<car>();
        allPass = new ArrayList<Passenger>();
        int carNum = myCarNum;
        int passNum = 50;
        for(int i = 0; i < carNum; i++){
                car c = new car();
                allCars.add(c);
            }

        for(int i = 0; i < passNum; i++){
                Passenger p = new Passenger();
                allPass.add(p);
            }
    }

    public ArrayList<Passenger> getAllPass(){
        return allPass;
    }

    public void createStations(){
 
        for(int i = 0; i <= 31; i++){
            ArrayList<car> c = new ArrayList<car>();
            ArrayList<Passenger> p = new ArrayList<Passenger>();
            for (int j = allCars.size() - 1; j >= 0; j--) {
                car car = allCars.get(j);
                if(car.getStart_Loc() == i){
                    allCars.remove(j);
                    c.add(car);
                    
                }
            }
            for (int k = allPass.size() - 1; k >= 0; k--) {
                Passenger passenger = allPass.get(k);
                if(passenger.getStart_Loc() == i){
                    allPass.remove(k);
                    p.add(passenger);
                }
            }
            station s = new station(p,c);
            stations.add(s);
        }
    }


    public ArrayList<station> returnStations(){
        return stations;
    
    }

    


    public void exchange(){
    for(int i = 0; i < stations.size(); i++){
        station s = stations.get(i);
        s.exchange();
        s.parkCar();
        }
    }



    public void redistributeCars() {
        ArrayList<car> movedCars = new ArrayList<car>();
        for (int i = 0; i < stations.size(); i++) {
            station s = stations.get(i);
            ArrayList<car> stationCars = s.getCars();
            for (int j = stationCars.size() - 1; j >= 0; j--) {
                car c = stationCars.get(j);
                movedCars.add(c);
                stationCars.remove(j);
            }
        }
        for (int i = 0; i < movedCars.size(); i++) {
            movedCars.get(i).move();
        }
        for (int i = 0; i < movedCars.size(); i++) {
            car c = movedCars.get(i);
            int newPosition = c.getCurrent_Pos();
            stations.get(newPosition).addCar(c);
        }
    }


    public ArrayList<station> getStations(){
        return stations;
    }

    public String printStations(){
        String StationsConstr = "";
        for(int i = 0; i < stations.size(); i++){
            StationsConstr += "Station " + i + ": " + stations.get(i);
        }

        return StationsConstr;
    }


    public boolean isDone() {
        boolean anyCarsLeft = false;
        for (int i = 0; i < stations.size(); i++) {
            if (stations.get(i).getCars().size() > 0) {
                anyCarsLeft = true;
            }
        }

    return !anyCarsLeft;
}


    public ArrayList<car> returnAllCars(){
        return allCars;
    }

    




    public String toString(){
        return "Stations: " + printStations();
    }
            

    }
    









