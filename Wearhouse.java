import java.util.ArrayList;
import java.util.List;

public class Wearhouse {

    private List<Parcel> parcelList = new ArrayList<>();
    private List<Parcel> shippedParcelList = new ArrayList<>();
    private double maxCapacityVolume = 60;

    public Wearhouse(double maxCapacityVolume) {
        this.maxCapacityVolume = maxCapacityVolume;

        parcelList.add(new Parcel(
                341,
                new Address("Albania", "Tirana", "1001", "Blloku", "125"),
                new Address("Albania", "Durres", "2001", "Plazh", "456"),
                2,
                new Size(15, 25, 35)));

        parcelList.add(new Parcel(
                342,
                new Address("Albania", "Tirana", "1002", "Kombinat", "234"),
                new Address("Albania", "Vlore", "9401", "Uji i Ftohte", "567"),
                1,
                new Size(20, 35, 45)));

        parcelList.add(new Parcel(
                343,
                new Address("Albania", "Durres", "2002", "Currila", "345"),
                new Address("Albania", "Tirana", "1003", "Laprakë", "678"),
                3,
                new Size(30, 40, 50)));

                parcelList.add(new Letter(
                    new Address("Albania", "Tirana", "1001", "Niko Avrami", "23"),
                    new Address("Albania", "Tirana", "1001", "Niko Avrami", "23")));

                
    }

    public List<Parcel> getParcelList() {
        return List.copyOf(parcelList);
    }

    public List<Parcel> getShippedParcelList() {
        return List.copyOf(shippedParcelList);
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
            System.out.println("It dont fit");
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

    public boolean addDeliveredParcel(Parcel parcel) {

        // Add the parcel to the wearhouse
        parcelList.add(parcel);
        return true;

    }

    public Parcel findParcel(String parcelId) {

        for (Parcel parcel : this.parcelList) {
            if (parcel.getId().equals(parcelId)) {
                return parcel;
            }
        }

        return null;

    }

    public boolean removeParcelById(String parcelId) {
        if (parcelId == null || parcelId.isBlank()) {
            return false;
        }

        for (Parcel parcel : parcelList) {
            if (parcel.getId().equals(parcelId)) {
                this.parcelList.remove(parcel);
                return true;
            }
        }

        return false;
    }

}
