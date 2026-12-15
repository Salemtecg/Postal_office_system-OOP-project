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

    public void printMenu() {
        System.out.printf(
                """
                        ---=== Menu ===---

                        1. Add Parcel
                        2. Add Client
                        3. Add Driver
                        4. List Parcels
                        5. List Clients
                        6. List Drivers
                        7. Assign Parcel
                        8. Ship Parcel
                        9. View Statistics

                        0. Quit
                        """);
        System.out.print("Your Choice: ");
    }

    public boolean handleInput(int userInput) {
        boolean closeFlag = true;
        System.out.println("\n\n");

        switch (userInput) {
            case 1:
                // Add a parcel
                this.addNewParcel();
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                // List all parcels
                this.listParcels();
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;

            case 0:
                closeFlag = false;
                break;

            default:
                break;
        }

        return closeFlag;
    };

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

        Parcel newParcel = new Parcel( weight, origin, destination, value, size);
        return this.postalOffice.addParcel(newParcel);
    }

    public void listParcels() {
        List<Parcel> parcelList = this.postalOffice.getParcelList();
        System.out.println("Showing " + parcelList.size() + " Parcels ...");
        for (Parcel parcel : parcelList) {
            System.out.println(parcel);
        }
    }

    public void printParcleByValue(){

        List<Parcel> parcels  = this.postalOffice.getSupervisor().getWearhouse().getParcelList();
        List<Parcel> sortedParcels = new  ArrayList <Parcel>(parcels);
        Collections.sort(sortedParcels);


        for (Parcel parcel : sortedParcels) {
            System.out.println(parcel);
        }




    }

}
