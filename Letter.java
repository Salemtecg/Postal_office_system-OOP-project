
public class Letter extends Parcel {

    public Letter(Address from, Address to) {
        super(10, from, to, 20, new Size(20, 10, 1));
    }

    @Override
    public String toString() {
        return super.toString();
    }

}
