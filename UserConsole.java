import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class UserConsole {

    private PostalOffice postalOffice;
    private Scanner input;

    public UserConsole(PostalOffice postalOffice, Scanner input) {
        this.postalOffice = postalOffice;
        this.input = input;
    }

    public void run() {
        boolean running = true;
        do {
            this.printMenu();
            int userInput = this.input.nextInt();
            running = this.handleInput(userInput);

        } while (running);

    }

    public void confirm() {
        System.out.print("Press Enter to continue ...");
        String c = this.input.nextLine();
        c = this.input.nextLine();
    }

    public void printMenu() {
        System.out.printf(
                """



                        ---=== Menu ===---

                        1. Add
                        2. List
                        3. Assign Parcel
                        4. Ship Parcel
                        5. View Statistics

                        0. Quit
                        Your Choice: """);
    }

    public boolean handleInput(int userInput) {
        boolean closeFlag = true;

        switch (userInput) {
            case 1:
                this.printAddMenu();
                int addUserInput = this.input.nextInt();
                this.handleAddInput(addUserInput);
                break;
            case 2:
                this.printListMenu();
                int listUserInput = this.input.nextInt();
                this.handleListInput(listUserInput);
                break;
            case 3:
                if (!this.assignToDriver()) {
                    System.out.println("Could not assign!");
                }
                break;
            case 4:
                if (!this.shipParcel()) {
                    System.out.println("Could not ship parcel!");
                }
                break;
            case 5:
                this.printStatistics();
                break;
            case 0:
                return false;

            default:
                break;

        }

        this.confirm();
        return closeFlag;
    };

    // Adding

    public void printAddMenu() {
        System.out.printf("""



                ---=== Add ===---
                1. Parcel
                2. Letter
                3. Special Parcel
                4. Client
                5. Driver

                0. Quit

                Your choice: """);

    }

    public boolean handleAddInput(int addUserInput) {
        switch (addUserInput) {
            case 1:
                if (!this.addNewParcel()) {
                    System.out.println("Could not add Parcel!");
                }
                break;
            case 2:
                if (!this.addNewLetter()) {
                    System.out.println("Could not add Parcel!");
                }
                break;
            case 3:
                if (!this.addNewSpecialParcel()) {
                    System.out.println("Could not add Parcel!");
                }
                break;
            case 4:
                if (!this.addNewClient()) {
                    System.out.println("Could not add Client!");
                }
                break;
            case 5:
                if (!this.addNewDrivers()) {
                    System.out.println("Could not add Client!");
                }
                break;
            case 0:
                return false;

            default:
                return false;
        }
        return true;
    }

    public boolean addNewParcel() {
        System.out.println("---=== Registering new Parcel ===---\n");

        this.listClients();
        if (this.postalOffice.getClinetList().size() == 0) {
            System.out.println("No clients registered!");
            return false;
        }
        System.out.print("\nChose an ID: ");
        Client selectedClient = this.postalOffice.getClientById(this.input.next());
        if (selectedClient == null) {
            return false;
        }

        // Get the weight
        System.out.print("Weight (gr): ");
        double weight = this.input.nextDouble();
        this.input.nextLine();

        // Get the Origin
        System.out.print("Origin (State City Postal_Code Street House_Number): ");
        String totalOriginAddress = this.input.nextLine();
        String[] originAddressParts = totalOriginAddress.split("\\s+");

        Address origin = new Address(originAddressParts[0], originAddressParts[1], originAddressParts[2],
                originAddressParts[3], originAddressParts[4]);

        // Get the Destination
        System.out.print("Destination (State City Postal_Code Street House_Number): ");
        String totalDestinationAddress = this.input.nextLine();
        String[] destinationAddressParts = totalDestinationAddress.split("\\s+");
        Address destination = new Address(destinationAddressParts[0], destinationAddressParts[1],
                destinationAddressParts[2], destinationAddressParts[3], destinationAddressParts[4]);

        // Get the Value
        System.out.print("Approximate value of contents (LEK): ");
        double value = this.input.nextDouble();

        // Get the Size
        System.out.print("Size (width, length, height)(cm): ");
        double width = this.input.nextDouble();
        double height = this.input.nextDouble();
        double length = this.input.nextDouble();
        Size size = new Size(width, height, length);

        Parcel newParcel = new Parcel(weight, origin, destination, value, size);
        selectedClient.addParcelId(newParcel.getId());
        return this.postalOffice.getSupervisor().getWearhouse().addParcel(newParcel);
    }

    public boolean addNewLetter() {
        System.out.println("---=== Registering new Letter ===---\n");

        this.listClients();
        if (this.postalOffice.getClinetList().size() == 0) {
            System.out.println("No clients registered!");
            return false;
        }
        System.out.print("\nChose an ID: ");
        Client selectedClient = this.postalOffice.getClientById(this.input.next());
        if (selectedClient == null) {
            return false;
        }

        this.input.nextLine();
        // Get the Origin
        System.out.print("Origin (State City Postal_Code Street House_Number): ");
        String totalOriginAddress = this.input.nextLine();
        String[] originAddressParts = totalOriginAddress.split("\\s+");

        Address origin = new Address(originAddressParts[0], originAddressParts[1], originAddressParts[2],
                originAddressParts[3], originAddressParts[4]);

        // Get the Destination
        System.out.print("Destination (State City Postal_Code Street House_Number): ");
        String totalDestinationAddress = this.input.nextLine();
        String[] destinationAddressParts = totalDestinationAddress.split("\\s+");
        Address destination = new Address(destinationAddressParts[0], destinationAddressParts[1],
                destinationAddressParts[2], destinationAddressParts[3], destinationAddressParts[4]);

        this.input.nextLine();

        Parcel newLetter = new Letter(origin, destination);
        selectedClient.addParcelId(newLetter.getId());
        return this.postalOffice.getSupervisor().getWearhouse().addParcel(newLetter);
    }

    public boolean addNewSpecialParcel() {
        System.out.println("---=== Registering new Special Parcel ===---\n");

        this.listClients();
        if (this.postalOffice.getClinetList().size() == 0) {
            System.out.println("No clients registered!");
            return false;
        }
        System.out.print("\nChose an ID: ");
        Client selectedClient = this.postalOffice.getClientById(this.input.next());
        if (selectedClient == null) {
            return false;
        }

        // Get the weight
        System.out.print("Weight (gr): ");
        double weight = this.input.nextDouble();
        this.input.nextLine();

        // Get the Origin
        System.out.print("Origin (State City Postal_Code Street House_Number): ");
        String totalOriginAddress = this.input.nextLine();
        String[] originAddressParts = totalOriginAddress.split("\\s+");

        Address origin = new Address(originAddressParts[0], originAddressParts[1], originAddressParts[2],
                originAddressParts[3], originAddressParts[4]);

        // Get the Destination
        System.out.print("Destination (State City Postal_Code Street House_Number): ");
        String totalDestinationAddress = this.input.nextLine();
        String[] destinationAddressParts = totalDestinationAddress.split("\\s+");
        Address destination = new Address(destinationAddressParts[0], destinationAddressParts[1],
                destinationAddressParts[2], destinationAddressParts[3], destinationAddressParts[4]);

        // Get the Value
        System.out.print("Approximate value of contents (LEK): ");
        double value = this.input.nextDouble();

        // Get the Size
        System.out.print("Size (width, length, height)(cm): ");
        double width = this.input.nextDouble();
        double height = this.input.nextDouble();
        double length = this.input.nextDouble();
        Size size = new Size(width, height, length);

        System.out.print("""
                What type:
                1. Food
                2. Fragile
                3. Hazardous
                4. Luxury

                Your choice: """);

        int userChoice = this.input.nextInt();
        SpecialType type;
        switch (userChoice) {
            case 1:
                type = SpecialType.FOOD_ITEM;
                break;
            case 2:
                type = SpecialType.FRAGILE_ITEM;
                break;
            case 3:
                type = SpecialType.HAZARDOUS_ITEM;
                break;
            case 4:
                type = SpecialType.LUXURY_ITEM;
                break;

            default:
                return false;
        }

        Parcel newSpecialParcel = new SpecialParcel(weight, origin, destination, value, size, type);
        selectedClient.addParcelId(newSpecialParcel.getId());
        return this.postalOffice.getSupervisor().getWearhouse().addParcel(newSpecialParcel);
    }

    private boolean addNewClient() {
        System.out.println("---=== Registering new Client ===---\n");

        System.out.print("Name: ");
        String name = this.input.next();

        System.out.print("Surname: ");
        String surname = this.input.next();

        Client newClient = new Client(name, surname);
        return this.postalOffice.addClient(newClient);
    }

    private boolean addNewDrivers() {
        System.out.println("---=== Registering new Driver ===---\n");

        System.out.print("Name: ");
        String name = this.input.next();

        System.out.print("Surname: ");
        String surname = this.input.next();

        System.out.print("Max ammount of letters: ");
        int maxLetters = this.input.nextInt();

        System.out.print("Max weight (gr): ");
        double maxWeight = this.input.nextDouble();

        Driver newDriver = new Driver(name, surname, maxLetters, maxWeight);
        return this.postalOffice.getSupervisor().addDriver(newDriver);
    }

    // Listing
    public void printListMenu() {
        System.out.printf("""



                ---=== List ===---
                1. Wearhouse Parcels
                2. Client Parcels
                3. Driver Parcels
                4. Shiped Parcels
                5. Clients
                6. Drivers

                0. Quit

                Your choice: """);

    }

    public boolean handleListInput(int listUserInput) {
        switch (listUserInput) {
            case 1:
                // Print Parcels
                this.listParcels();
                break;
            case 2:
                this.listClientParcels();
                break;
            case 3:
                this.listDriverParcels();
                break;
            case 4:
                this.listShippedParcels();
                break;
            case 5:
                this.listClients();
                break;
            case 6:
                // Print Drivers
                this.listDrivers();
                break;
            case 0:
                return false;

            default:
                return false;
        }
        return true;
    }

    public void listParcels() {
        List<Parcel> parcelList = this.postalOffice.getSupervisor().getWearhouse().getParcelList();
        System.out.println("Showing " + parcelList.size() + " Parcels ...");
        for (Parcel parcel : parcelList) {
            System.out.println(parcel);
        }
    }

    public void listClients() {
        List<Client> clientList = this.postalOffice.getClinetList();
        System.out.println("Showing " + clientList.size() + " Clients ...");
        for (Client client : clientList) {
            System.out.println(client);
        }

    }

    public void listDrivers() {

        List<Driver> driverList = this.postalOffice.getSupervisor().getDriverList();
        System.out.println("Showing " + driverList.size() + " Drivers ...");
        for (Driver driver : driverList) {
            System.out.println(driver);
        }

    }

    public void listClientParcels() {
        this.listClients();
        if (this.postalOffice.getClinetList().size() == 0) {
            System.out.println("No clients registered!");
            return;
        }
        System.out.println("\nChose an ID: ");
        Client selectedClient = this.postalOffice.getClientById(this.input.next());
        if (selectedClient == null) {
            return;
        }

        for (String parcelId : selectedClient.getParcelList()) {
            System.out.println(this.postalOffice.getSupervisor().getWearhouse().findParcel(parcelId));
        }

    }

    public void listDriverParcels() {
        this.listDrivers();
        if (this.postalOffice.getSupervisor().getDriverList().size() == 0) {
            System.out.println("No drivers registered!");
            return;
        }
        System.out.println("\nChose an ID: ");
        Driver selectedDriver = this.postalOffice.getSupervisor().getDriverById(this.input.next());
        if (selectedDriver == null) {
            return;
        }

        for (Parcel parcel : selectedDriver.getParcelList()) {
            System.out.println(parcel);
        }

    }

    public void listShippedParcels() {
        for (Parcel parcel : this.postalOffice.getSupervisor().getWearhouse().getShippedParcelList()) {
            System.out.println(parcel);
        }

    }

    // Assign

    public boolean assignToDriver() {

        listParcels();

        System.out.print("\nParcel ID: ");
        String parcelId = this.input.next();
        Parcel selectedParcel = this.postalOffice.getSupervisor().getWearhouse().findParcel(parcelId);

        if (selectedParcel == null) {
            System.out.println("Parcel id is incorrect!");
            return false;
        }

        List<Driver> avaliableDrivers = this.postalOffice.getSupervisor().getDriverList();

        if (avaliableDrivers.size() == 0) {
            System.out.println("No avaliable drivers that can take this parcel!");
            return false;
        }

        for (Driver driver : avaliableDrivers) {
            System.out.println(driver);
        }

        System.out.print("Driver ID: ");
        String driverId = this.input.next();

        return this.postalOffice.getSupervisor().assignParcel(parcelId, driverId);
    }

    // Ship

    public boolean shipParcel() {

        listDrivers();

        System.out.print("\nDriver ID: ");
        String driverId = this.input.next();
        Driver selectedDriver = this.postalOffice.getSupervisor().findDriver(driverId);

        if (selectedDriver == null) {
            System.out.println("Driver id is incorrect!");
            return false;
        }

        List<Parcel> avaliableParcels = selectedDriver.getParcelList();

        if (avaliableParcels.size() == 0) {
            System.out.println("No avaliable parcels that can be delivered!");
            return false;
        }

        for (Parcel parcel : avaliableParcels) {
            System.out.println(parcel);
        }

        System.out.print("Parcel ID: ");
        String parcelId = this.input.next();

        return selectedDriver.deliverParcel(parcelId, this.postalOffice.getSupervisor().getWearhouse());
    }

    // Other

    public void printStatistics() {
        System.out.printf("""
                    Parcels in wearhouse : %d
                    Shipped Parcels : %d
                    Clients: %d
                    Drivers: %d
                """,
                this.postalOffice.getSupervisor().getWearhouse().getParcelList().size(),
                this.postalOffice.getSupervisor().getWearhouse().getShippedParcelList().size(),
                this.postalOffice.getClinetList().size(),
                this.postalOffice.getSupervisor().getDriverList().size());
    }

    public void printParcleByValue() {

        List<Parcel> parcels = this.postalOffice.getSupervisor().getWearhouse().getParcelList();
        List<Parcel> sortedParcels = new ArrayList<Parcel>(parcels);
        Collections.sort(sortedParcels);

        for (Parcel parcel : sortedParcels) {
            System.out.println(parcel);
        }

    }

}
