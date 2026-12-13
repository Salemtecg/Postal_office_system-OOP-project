import java.util.Scanner;

public class PostalApp {

    public static void main(String[] args) {

        Wearhouse wearhouse = new Wearhouse(100000);
        Supervisor supervisor = new Supervisor(10, wearhouse);
        PostalOffice office = new PostalOffice(supervisor);
        Scanner input = new Scanner(System.in);
        UserConsole console = new UserConsole(office, input);

        console.run();

    }

}
