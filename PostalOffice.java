import java.util.ArrayList;
import java.util.List;

public class PostalOffice {

    private BankAccount bankAccount;
    private List<Client> clientList = new ArrayList<>();
    private Supervisor supervisor;

    public PostalOffice(BankAccount bankAccount, Supervisor supervisor) {
        this.bankAccount = bankAccount;
        this.supervisor = supervisor;
    }

    public List<Client> getClinetList() {
        return List.copyOf(clientList);
    }

    public Supervisor getSupervisor() {
        return supervisor;
    }

    public Client getClientById(String clientId) {
        for (Client client : clientList) {
            if (client.getId().equals(clientId)) {
                return client;
            }
        }
        return null;
    }

    public boolean addClient(Client client) {

        this.clientList.add(client);

        return true;

    }

    @Override
    public String toString() {
        return "Nth atm";
    }

}
