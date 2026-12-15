import java.util.ArrayList;
import java.util.List;


public class PostalOffice {

    private BankAccount bankAccount;
    private List<Client> clientList = new ArrayList<>();
    private Supervisor supervisor;

    public PostalOffice(BankAccount bankAccount, List<Client> clientList, Supervisor supervisor){
        this.bankAccount = bankAccount;
        this.clientList = clientList;
        this.supervisor = supervisor;
    }
    

    public List<Client> getClinetList() {
        return List.copyOf(clientList);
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
            clientList.add(newClient);
        } catch (Exception e) {
            System.out.println("You fucked up " + e);
        }

        return true;

    }

     @Override
    public String toString() {
        return "Nth atm";
    }

}
