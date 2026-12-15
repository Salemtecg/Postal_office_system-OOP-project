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
        printParcleByValue();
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

    public void printAddMenu() {
        System.out.printf("""



                ---=== Add ===---
                1. Parcel
                2. Client
                3. Driver

                0. Quit

                Your choice: """);

    }

    public void printListMenu() {
        System.out.printf("""



                ---=== List ===---
                1. Parcels
                2. Clients
                3. Drivers

                0. Quit

                Your choice: """);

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
                break;
            case 4:
                break;
            case 5:
                break;
            case 0:
                closeFlag = false;
                break;

            default:
                break;
        }

        return closeFlag;
    };

    public boolean handleAddInput(int addUserInput) {
        switch (addUserInput) {
            case 1:
                // Print Parcels
                if (this.addNewParcel()) {
                    System.out.println("Could not add Parcel!");
                }
                break;
            case 2:
                // Print Clients
                this.listClients();
                break;
            case 3:
                // Print Drivers
                this.listDrivers();
                break;
            case 0:
                return false;

            default:
                return false;
        }
        this.confirm();
        return true;
    }

    public boolean handleListInput(int listUserInput) {
        switch (listUserInput) {
            case 1:
                // Print Parcels
                this.listParcels();
                break;
            case 2:
                // Print Clients
                this.listClients();
                break;
            case 3:
                // Print Drivers
                this.listDrivers();
                break;
            case 0:
                return false;

            default:
                return false;
        }
        this.confirm();
        return true;
    }

    public boolean addNewParcel() {
        System.out.println("---=== Registering new Parcel ===---\n");

        // Get the weight
        System.out.print("Weight (gr): ");
        double weight = this.input.nextDouble();
        this.input.nextLine();

        // Get the Origin
        System.out.print("Origin (State City Postal_Code Street House_Number): ");
        String totalOriginAddress = this.input.nextLine();
        String[] originAddressParts = totalOriginAddress.split("\\s+");
        System.out.println(originAddressParts.length);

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
        return this.postalOffice.getSupervisor().getWearhouse().addParcel(newParcel);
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

    public void printParcleByValue() {

        List<Parcel> parcels = this.postalOffice.getSupervisor().getWearhouse().getParcelList();
        List<Parcel> sortedParcels = new ArrayList<Parcel>(parcels);
        Collections.sort(sortedParcels);

        for (Parcel parcel : sortedParcels) {
            System.out.println(parcel);
        }

    }

}
