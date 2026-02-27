import java.util.ArrayList;
public class tester {
    public static void main(String[] args){
        manager manager = new manager();
        while(manager.getDone() != true){
            manager.createStations();
            manager.exchange();
            manager.move();
            manager.isDone();
            manager.toString();

        }
        int passDone = 0;
        ArrayList<station> stations = manager.getStations();
        for(int i = 0; i < stations.size(); i++){
            station station = stations.get(i);
            passDone += (station.getParked()).size();
        }

        System.out.print(passDone/(manager.getAllPass().size()));











    }
    
    














}
