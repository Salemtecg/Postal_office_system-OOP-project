
public abstract class Person {

    public static final int ID_MIN_LENGTH = 5;

    private String name;
    private String surname;
    private final String id;
    public static int avaliableIdCounter = 0;

    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.id = generateId();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    protected String generateId() {
        return "P";
    }

    // Used to add zeros to the start of the id so all ids have the same length
    protected static String zeroFill(int value, int length) {

        String valueString = String.valueOf(value);
        int valueLength = valueString.length();
        int difference = length - valueLength;

        for (int i = 0; i < difference; i++) {
            valueString = '0' + valueString;
        }

        return valueString;
    }

    @Override
    public String toString() {
        return this.getClass() + " (" + this.id + ") " + this.name + " " + this.surname;
    }

    @Override
    public boolean equals(Object obj) {
        // Reject null
        if (obj == null) {
            return false;
        }

        // Reject non Person classes
        if (!(obj instanceof Person)) {
            return false;
        }

        Person person = (Person) obj;
        // Only equal if the id matches
        return person.getId().equals(this.id);
    }
}