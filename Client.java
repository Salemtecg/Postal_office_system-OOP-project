import java.util.ArrayList;
import java.util.List;

public class Client extends Person implements Comparable <Client>{

    private List<String> parcelList = new ArrayList<>();

    public Client(String name, String surname) {
        super(name, surname);
    }

    public boolean addParcelId(String parcelId) {

        // A Client can't have the same parcel id twice
        if (this.parcelList.contains(parcelId)) {
            return false;
        }

        parcelList.add(parcelId);
        return true;
    }

    public List<String> getParcelList() {
        return parcelList;
    }

    @Override
    protected String generateId() {
        return "C" + zeroFill(avaliableIdCounter++, ID_MIN_LENGTH);
    }

    @Override
    public String toString() {
        return "Client (" + getId() + ") " + getName() + " " + getSurname() + ": " + this.parcelList.size()
                + " total Parcels.";
    }

    @Override
    public int compareTo(Client otherClient) {
        if (parcelList.size() < otherClient.getParcelList().size()){
            return -1;
        }
        if(parcelList.size() > otherClient.getParcelList().size()){
            return 1;
        }
        return 0;
    }

}
