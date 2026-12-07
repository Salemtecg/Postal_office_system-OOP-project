

public class Letter extends Parcel {

    private boolean stamped;
    
  
    public Letter( String id ,Address from,Address to, boolean stamped){
        super(id,10,from,to,20,new Size(20,10,1));
        this.stamped = stamped;

    }

    @Override
    public String toString() {
        return super.toString() + " Stamped: "+ this.stamped;
    }
    
}
