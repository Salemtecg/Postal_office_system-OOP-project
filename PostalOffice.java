import java.util.ArrayList;
import java.util.List;

public class PostalOffice {

    private BankAccount bankAccount;
    private List<Client> clientList = new ArrayList<>();
    private Supervisor supervisor;

    public PostalOffice(BankAccount bankAccount, Supervisor supervisor) {
        this.bankAccount = bankAccount;
        this.supervisor = supervisor;
        this.clientList.add(new Client("Marina", "Shqau"));
        this.clientList.add(new Client("Ernest", "Elezi"));

        clientList.get(0).addParcelId("0");
        clientList.get(0).addParcelId("1");

        
        clientList.get(1).addParcelId("2");
        clientList.get(1).addParcelId("3");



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

}
