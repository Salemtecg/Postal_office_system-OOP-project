import java.util.ArrayList;
import java.util.List;

public class PostalOffice {

    private List<Client> clinetList = new ArrayList<>();
    private Supervisor supervisor;

    public PostalOffice(Supervisor supervisor) {
        this.supervisor = supervisor;
    }

    public List<Client> getClinetList() {
        return List.copyOf(clinetList);
    }

    public List<Parcel> getParcelList() {
        return this.supervisor.getParcelList();
    }

    public Supervisor getSupervisor() {
        return supervisor;
    }

    public boolean addParcel(Parcel parcel) {
        return this.supervisor.addParcel(parcel);
    }

    public boolean addClient(String name, String surname) {
        try {
            Client newClient = new Client(name, surname);
        } catch (Exception e) {
            System.out.println("You fucked up " + e);
        }

        return true;

    }

}
