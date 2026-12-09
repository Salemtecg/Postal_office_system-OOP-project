import java.util.ArrayList;
import java.util.List;

public class Wearhouse {

    private List<Parcel> parcelList = new ArrayList<>();
    private double maxCapacityVolume = 60;

    public Wearhouse(double maxCapacityVolume) {
        this.maxCapacityVolume = maxCapacityVolume;
    }

    public List<Parcel> getParcelList() {
        return List.copyOf(parcelList);
    }

    public double getMaxCapacityVolume() {
        return maxCapacityVolume;
    }

    // Gets the total volume the current parcels take up
    public double getCurrentCapacity() {

        double currentCapacity = 0;

        for (Parcel p : this.parcelList) {
            currentCapacity += p.getSize().getVolume();
        }

        return currentCapacity;

    }

    public boolean canAddParcel(Parcel parcel) {

        // Wearhouse can't hold a non existent Parcel
        if (parcel == null) {
            return false;
        }

        // Wearhouse can't hold duplicate Parcels
        if (this.parcelList.contains(parcel)) {
            return false;
        }

        // Wearhouse can't hold a Parcel if it will overfill
        if (this.getCurrentCapacity() + parcel.getSize().getVolume() >= this.maxCapacityVolume) {
            return false;
        }

        return true;

    }

    public boolean addParcel(Parcel parcel) {

        if (!this.canAddParcel(parcel))
            return false;

        // Add the parcel to the wearhouse
        parcelList.add(parcel);
        return true;

    }

    public Parcel findParcel(String parcelId) {

        for (Parcel parcel : this.parcelList) {
            if (parcel.getId() == parcelId) {
                return parcel;
            }
        }

        return null;

    }

}
