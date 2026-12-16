import java.util.ArrayList;
import java.util.List;

public class Supervisor {

    private int maxEmployees;
    private List<Driver> driverList = new ArrayList<Driver>();
    private Wearhouse wearhouse;

    public Supervisor(int maxEmployees, Wearhouse wearhouse) {
        this.maxEmployees = maxEmployees;
        this.wearhouse = wearhouse;

        driverList.add(new Driver("Jef", "Bez", 30, 50000));
    }

    public int getMaxEmployees() {
        return maxEmployees;
    }

    public List<Driver> getDriverList() {
        return List.copyOf(driverList);
    }

    public List<Driver> getDriversWithoutMaxWeightReached(double addedWeight) {

        List<Driver> driverList = new ArrayList<>();

        for (Driver driver : driverList) {

            System.out.println(driver);
            System.out.println(addedWeight);

            if (driver.getWeight() + addedWeight < driver.getMaxWeight()) {
                driverList.add(driver);
            }
        }

        return driverList;

    }

    public List<Driver> getDriversWithoutMaxLettersReached() {

        List<Driver> driverList = new ArrayList<>();
        for (Driver driver : driverList) {
            if (driver.getWeight() + 10 < driver.getMaxWeight() && driver.getLetterCount() != driver.getMaxLetters()) {
                driverList.add(driver);
            }
        }
        System.out.println(driverList.size());
        return driverList;
    }

    public Wearhouse getWearhouse() {
        return wearhouse;
    }

    public void setMaxEmployees(int maxEmployees) {
        this.maxEmployees = maxEmployees;
    }

    public boolean canAcceptDriver(Driver driver) {

        // Supervisor can't hold a non existent driver
        if (driver == null) {
            return false;
        }

        // Supervisor can't hold duplicate drivers
        if (this.driverList.contains(driver)) {
            return false;
        }

        // Supervisor can't hold more drivers than the employee limit
        if (driverList.size() == this.maxEmployees) {
            return false;
        }

        return true;

    }

    public boolean addDriver(Driver driver) {

        // Check if were allowed to add the driver
        if (!this.canAcceptDriver(driver))
            return false;

        // Add the driver to the list
        this.driverList.add(driver);
        return true;
    }

    public Driver findDriver(String driverId) {

        for (Driver driver : driverList) {
            if (driver.getId().equals(driverId)) {
                return driver;
            }
        }

        return null;

    }

    public boolean assignParcel(String parcelId, String driverId) {

        Driver driver = findDriver(driverId);
        Parcel parcel = this.wearhouse.findParcel(parcelId);

        // Supervisor can't assign a non existent Parcel or to a non existent Driver
        if (driver == null || parcel == null) {
            return false;
        }

        if (!driver.acceptParcel(parcel)) {
            System.out.println("Driver did not accept parcel");
            return false;
        }

        this.wearhouse.removeParcelById(parcelId);

        return true;

    }

    public Driver getDriverById(String driverId) {
        for (Driver driver : driverList) {
            if (driver.getId().equals(driverId)) {
                return driver;
            }
        }
        return null;
    };

}
