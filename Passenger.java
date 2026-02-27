public class Passenger{
    private int start_loc;
    private int destination;
    private static int ID_Gen = 0; 
    private int ID;

    public Passenger(){
        start_loc = (int)((Math.random()) * 32);
        destination = (int)((Math.random()) * 32);
        ID = ID_Gen;
        ID_Gen++;
        if(destination == start_loc){
            while(destination != start_loc){
                destination = (int)((Math.random()) * 32);
            }
            
        }
    }

    public int getStart_Loc(){
        return start_loc;

    }

    public int getDestination(){
        return destination;

    }

    public int getID(){
        return ID;
    }


    public String toString(){

        return "Starting Location: " + start_loc + " Destination: " + destination + " ID: " + ID;
    }


}