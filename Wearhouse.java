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

        parcelList.add(new Parcel(
                344,
                new Address("Albania", "Shkoder", "4001", "Rus", "456"),
                new Address("Albania", "Elbasan", "3001", "Qender", "789"),
                1,
                new Size(10, 20, 30)));

        parcelList.add(new Parcel(
                345,
                new Address("Albania", "Vlore", "9402", "Lungomare", "567"),
                new Address("Albania", "Tirana", "1004", "Don Bosko", "890"),
                2,
                new Size(25, 35, 45)));

        parcelList.add(new Parcel(
                346,
                new Address("Albania", "Elbasan", "3002", "Bradashesh", "678"),
                new Address("Albania", "Durres", "2003", "Spitalle", "901"),
                1,
                new Size(15, 30, 40)));

        parcelList.add(new Parcel(
                347,
                new Address("Albania", "Korce", "7001", "Qender", "789"),
                new Address("Albania", "Berat", "5001", "Mangalem", "102"),
                3,
                new Size(40, 50, 60)));

        parcelList.add(new Parcel(
                348,
                new Address("Albania", "Fier", "9301", "Apollonia", "890"),
                new Address("Albania", "Tirana", "1005", "Ali Demi", "213"),
                2,
                new Size(20, 20, 30)));

        parcelList.add(new Parcel(
                349,
                new Address("Albania", "Berat", "5002", "Uznove", "901"),
                new Address("Albania", "Shkoder", "4002", "Parruca", "324"),
                1,
                new Size(35, 45, 55)));

        parcelList.add(new Parcel(
                350,
                new Address("Albania", "Tirana", "1006", "Astir", "102"),
                new Address("Albania", "Korce", "7002", "Muzaka", "435"),
                2,
                new Size(20, 30, 40)));

        parcelList.add(new Parcel(
                351,
                new Address("Albania", "Lezhe", "4501", "Shengjin", "213"),
                new Address("Albania", "Vlore", "9403", "Pavaresia", "546"),
                1,
                new Size(15, 25, 35)));

        parcelList.add(new Parcel(
                352,
                new Address("Albania", "Tirana", "1007", "Selite", "324"),
                new Address("Albania", "Fier", "9302", "Qender", "657"),
                3,
                new Size(45, 55, 65)));

        parcelList.add(new Parcel(
                353,
                new Address("Albania", "Pogradec", "7301", "Tushemisht", "435"),
                new Address("Albania", "Tirana", "1008", "Myslym Shyri", "768"),
                2,
                new Size(25, 30, 35)));

        parcelList.add(new Parcel(
                354,
                new Address("Albania", "Gjirokaster", "6001", "Palorto", "546"),
                new Address("Albania", "Durres", "2004", "Nishtulla", "879"),
                1,
                new Size(30, 40, 50)));

        parcelList.add(new Parcel(
                355,
                new Address("Albania", "Tirana", "1009", "Fresku", "657"),
                new Address("Albania", "Elbasan", "3003", "5 Maji", "980"),
                2,
                new Size(20, 25, 30)));

        parcelList.add(new Parcel(
                356,
                new Address("Albania", "Sarande", "9701", "Qender", "768"),
                new Address("Albania", "Tirana", "1010", "Komuna e Parisit", "191"),
                3,
                new Size(50, 60, 70)));

        parcelList.add(new Parcel(
                357,
                new Address("Albania", "Kukes", "8501", "Qender", "879"),
                new Address("Albania", "Shkoder", "4003", "Bahcallek", "202"),
                1,
                new Size(10, 15, 25)));

        parcelList.add(new Parcel(
                358,
                new Address("Albania", "Tirana", "1011", "Yzberisht", "980"),
                new Address("Albania", "Berat", "5003", "Ura Vajgurore", "313"),
                2,
                new Size(35, 40, 45)));

        parcelList.add(new Parcel(
                359,
                new Address("Albania", "Peshkopi", "8301", "Qender", "191"),
                new Address("Albania", "Vlore", "9404", "Radhime", "424"),
                1,
                new Size(20, 35, 50)));

        parcelList.add(new Parcel(
                360,
                new Address("Albania", "Tirana", "1012", "Kashar", "202"),
                new Address("Albania", "Gjirokaster", "6002", "18 Shtatori", "535"),
                3,
                new Size(40, 45, 55)));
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
            if (parcel.getId() == parcelId) {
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
