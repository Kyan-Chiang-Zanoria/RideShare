import java.util.ArrayList;
public class tester {
    public static void main(String[] args){
        manager manager20 = new manager(20);
        manager manager50 = new manager(50);

        manager20.createStations();
        manager20.exchange();
        manager20.isDone();
        manager50.createStations();
        manager50.exchange();
        manager50.isDone();
        while(manager20.isDone() != true){
            manager20.exchange();     
            manager20.redistributeCars();
            manager20.exchange();
            manager20.isDone();
            manager50.exchange();     
            manager50.redistributeCars();
            manager50.exchange();
            manager50.isDone();
            

        }
        int passDone20 = 0;
        ArrayList<station> stations20 = manager20.getStations();
        for (int i = 0; i < stations20.size(); i++) {
            station station = stations20.get(i);
            passDone20 += station.getCPassengers().size();
        }

        int passDone50 = 0;
        ArrayList<station> stations50 = manager50.getStations();
        for (int i = 0; i < stations50.size(); i++) {
            station station = stations50.get(i);
            passDone50 += station.getCPassengers().size();
        }

        System.out.println("Passengers completed for 20 cars: " + passDone20);
        System.out.println("Percent of Passengers Completed for 20 cars: " + (((double)passDone20/50) * 100));
        System.out.println("Passengers completed for 50 cars: " + passDone50);
        System.out.println("Percent of Passengers Completed for 50 cars: " + (((double)passDone50/50) * 100));












    }
    
    














}
