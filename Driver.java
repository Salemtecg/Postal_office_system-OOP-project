import java.util.ArrayList;
import java.util.List;

public class Driver extends Person implements Comparable <Driver> {

    private int maxLetters;
    private double maxWeight;

    private List<Parcel> parcelList = new ArrayList<Parcel>();

    public Driver(String name, String surname, int maxLetters, double maxWeight) {

        super(name, surname);
        this.maxLetters = maxLetters;
        this.maxWeight = maxWeight;

    }

    public int getMaxLetters() {
        return maxLetters;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    public double getWeight() {
        double total = 0;
        for (Parcel parcel : parcelList) {
            total += parcel.getWeight();
        }
        return total;
    }

    public int getLetterCount() {
        int letterCount = 0;
        for (Parcel parcel : parcelList) {
            if (parcel instanceof Letter) {
                letterCount++;
            }
        }
        return letterCount;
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

        // Cant hold if exeds max weight
        if (this.getWeight() + parcel.getWeight() > this.maxWeight) {
            return false;
        }

        // Cant hold if exeds max letters
        if (parcel instanceof Letter && this.getLetterCount() == maxLetters) {
            return false;
        }

        this.parcelList.add(parcel);

        return true;
    }

    public Parcel findParcelById(String parcelId) {
        for (Parcel parcel : parcelList) {
            if (parcel.getId().equals(parcelId)) {
                return parcel;
            }
        }
        return null;
    }

    public boolean deliverParcel(String parcelId, Wearhouse wearhouse) {
        if (parcelId == null || parcelId.isBlank()) {
            return false;
        }
        Parcel parcel = findParcelById(parcelId);
        if (parcel == null) {
            return false;
        }

        if (!parcel.deliver()) {
            return false;
        }

        wearhouse.addDeliveredParcel(parcel);
        parcelList.remove(parcel);

        return true;

    }

    @Override
    protected String generateId() {
        return "D-" + super.zeroFill(avaliableIdCounter++, ID_MIN_LENGTH);
    }

    @Override
    public String toString() {
        return super.getName() + " " + super.getSurname() + " (" + super.getId()
                + ") Max Letters: " + getMaxLetters() + " Max Weight: " + getMaxWeight() + " "
                + this.parcelList.size() + " Parcels";
    }


    @Override
    public int compareTo(Driver otherDriver) {
        if (parcelList.size() < otherDriver.getParcelList().size()){
            return -1;
        }
        if(parcelList.size() > otherDriver.getParcelList().size()){
            return 1;
        }
        return 0;
    }

}
