public class Main {

    public static void main(String[] args) {

        System.out.println(Package.class.getClass());

        Driver a = new Driver("Bob", "Bob", 0, 0, 0);
        Driver b = new Driver("Not", "Bob", 0, 0, 0);

        Client c = new Client("Bob", "Bob");
        Client d = new Client("Not", "Bob");

        System.out.println(c);
        System.out.println(d);

    }
}
