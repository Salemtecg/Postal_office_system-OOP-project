/*
 * Person
 */
public abstract class Person {

    private static final int ID_MIN_LENGTH = 5;

    private String name;
    private String surname;
    private final String id;
    private static int avaliableIdCounter = 0;

    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.id = "P-" + zeroFill(avaliableIdCounter, ID_MIN_LENGTH);
    }

    // Used to add zeros to the start of the id so all ids have the same length
    private static String zeroFill(int value, int length) {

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

    // TODO: Equals Overide
}