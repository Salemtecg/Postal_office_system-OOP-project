import java.util.ArrayList;
import java.util.List;

public class Client extends Person {

    private List<Parcel> parcelList = new ArrayList<>();

    public Client(String name, String surname) {
        super(name, surname);
    }

}
