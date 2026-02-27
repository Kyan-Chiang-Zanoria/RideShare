import java.util.ArrayList;
public class manager {
    public ArrayList<station> stations;
    public ArrayList<car> allCars;
    public ArrayList<Passenger> allPass;

    public manager(){
        ArrayList<station> stations = new ArrayList<station>();
        ArrayList<car> allCars = new ArrayList<car>();
        ArrayList<Passenger> allPass = new ArrayList<Passenger>();
        int carNum = (int)((Math.random() * (40 - 20 + 1)))+ 20;
        int passNum = (int)((Math.random() * (50 - 20 + 1)))+ 20;
        for(int i = 0; i <= carNum; i++){
                car c = new car();
                allCars.add(c);
            }

        for(int i = 0; i <= passNum; i++){
                Passenger p = new Passenger();
                allPass.add(p);
            }
    }

    public void createStations(){
 
        for(int i = 0; i <= 31; i++){
            ArrayList<car> c = new ArrayList<car>();
            ArrayList<Passenger> p = new ArrayList<Passenger>();
            for(int j = 0; j < allCars.size(); j++){
                car car = allCars.get(j);
                if(car.getStart_Loc() == i){
                    allCars.remove(car);
                    c.add(car);
                }
            }
            for(int k = 0; k < allPass.size(); k ++){
                Passenger passenger = allPass.get(k);
                if(passenger.getStart_Loc() == i){
                    allPass.remove(passenger);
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

    public void moveCars(){
    for(int i = 0; i <= 31; i++){
        station s = stations.get(i);
        ArrayList<car> cars = s.getCars();
        ArrayList<car> c = new ArrayList<car>();
        for(int j = 0; j < cars.size(); j++){
            car car = cars.get(j);
            cars.remove(car);
            allCars.add(car);
        }
        for(int j = 0; j < allCars.size(); j++){
                car car = allCars.get(j);
                if(car.getStart_Loc() == i){
                    allCars.remove(car);
                    c.add(car);
                }
            }



        }
    }


    public void exchange(){
    for(int i = 0; i < stations.size(); i++){
        station s = stations.get(i);
        s.exchange();
        s.parkCar();
        }
    }



    public void move(){
    for(int i = 0; i < stations.size(); i++){
        ArrayList<car> movingCar = new ArrayList<car>();
        station station = stations.get(i);
        for(int j = 0; j < (station.getCars()).size(); j--){
            car car = (station.getCars()).get(j);
            car.move();
            movingCar.add(car);
            (station.getCars()).remove(car);
        }
        station.removeCars();
        for(int k = 0; k < movingCar.size(); k--){
            car car = movingCar.get(k);
            allCars.add(car);
            movingCar.remove(car);
            }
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




    public String toString(){
        return "Stations: " + printStations();
    }
            

    }
    









