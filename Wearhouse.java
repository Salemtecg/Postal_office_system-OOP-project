import java.util.ArrayList;
import java.util.List;

public class Wearhouse {

    private List<Parcel> parcelList = new ArrayList<>();
    private List<Driver> driverList = new ArrayList<>();
    private double maxCapacity = 60;

    public Wearhouse(double maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    // TODO: Unfinished
    public boolean addParcel(Parcel parcel) {
        parcelList.add(parcel);
        return true;
    }

    // TODO: Unfinished
    public boolean assign(Parcel parcel, Driver driver) {
        return true;
    }

}
