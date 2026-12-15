import java.util.Scanner;

public class PostalApp {

    public static void main(String[] args) {

        Wearhouse wearhouse = new Wearhouse(1_000_000_000);
        Supervisor supervisor = new Supervisor(10, wearhouse);
        BankAccount account = new BankAccount(123457890);
        PostalOffice office = new PostalOffice(account, supervisor);
        Scanner input = new Scanner(System.in);
        UserConsole console = new UserConsole(office, input);

        console.run();

    }

}
