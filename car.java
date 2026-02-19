public class car {
    private int start_loc;
    private int dest;

    public car(){
        start_loc = (int)((Math.random() +1) * 32);
        dest = (int)((Math.random() +1) * 32);
    }

    public int getStart_Loc(){
        return start_loc;
    }
    
    public int getDest(){
        return dest;
    }
}
