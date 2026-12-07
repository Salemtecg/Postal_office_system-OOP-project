import java.util.ArrayList;
import java.util.List;

public class Driver extends Person {

    private int maxLetters;
    private int maxParcels;
    private int maxSpecialParcels;
    private int maxWeight;

    private List<Parcel> parcelList = new ArrayList<Parcel>();

    public Driver(String name, String surname, int maxLetters, int maxParcels, int maxWeight) {

        super(name, surname);

        this.maxLetters = maxLetters;
        this.maxParcels = maxParcels;
        this.maxWeight = maxWeight;

    }

    public int getMaxLetters() {
        return maxLetters;
    }

    public int getMaxParcels() {
        return maxParcels;
    }

    public int getMaxSpecialParcels() {
        return maxSpecialParcels;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public List<Parcel> getParcelList() {
        return List.copyOf(this.parcelList);
    }

    public boolean acceptParcel(Parcel parcel) {

        // Driver can't hold non egxistent parcels
        if (parcel == null) {
            return false;
        }

        // Driver can't hold a parcel twice
        if (this.parcelList.contains(parcel)) {
            return false;
        }

        return false;
    }

    @Override
    protected String generateId() {
        return "D-" + super.zeroFill(avaliableIdCounter++, ID_MIN_LENGTH);
    }

    @Override
    public String toString() {
        return "Driver (" + super.getId()
                + ") Parcel limits: " + getMaxLetters() + "L "
                + getMaxParcels() + "P "
                + getMaxSpecialParcels() + "SP "
                + this.parcelList.size() + " total Parcels";
    }

}
