//mari

public class Parcel implements Comparable<Parcel> {
    private String id;
    private double weight;
    private Address origin;
    private Address destination;
    private double value;
    private Size size;
    private boolean delivered;

    private final double DEFAULT_VOLUME = 8000;// ANYRHING BIGGER THAN A BOX 20x20x20 GETS A FEE
    private final double BASE_DISTANCE_FEE = 500;
    private final double EXTRA_SIZE_FEE = 200;
    private final double WEIGHT_FEE_INCREMENT = 100;
    private final double WEIGHT_FEE = 50;

    private static int idCount = 0;

    public Parcel(double weight, Address origin, Address destination, double value, Size size) {

        this.id = "" + idCount++;

        this.weight = required(weight, "Weight invalid");
        this.origin = (Address) required(origin, "Required origin invalid");
        this.destination = (Address) required(destination, "Required destination invalid");
        this.value = required(value, "Required value invalid");
        this.size = (Size) required(size, "Required size invalid");
        this.delivered = false;
    }

    // overide for strings
    public String required(String attribute, String error) {

        if (attribute == null || attribute.isBlank()) {
            throw new IllegalArgumentException(error);
        }
        return attribute;
    }

    // overide for non string objects
    public double required(double attribute, String error) {

        if (attribute <= 0) {
            throw new IllegalArgumentException(error);
        }
        return attribute;

    }

    // overide for non string objects
    public Object required(Object attribute, String error) {

        if (attribute == null) {
            throw new IllegalArgumentException(error);
        }
        return attribute;

    }

    public String getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }

    public Address getOrigin() {
        return origin;
    }

    public Address getDestination() {
        return destination;
    }

    public double getValue() {
        return value;
    }

    public Size getSize() {
        return size;
    }

    public boolean isDelivered() {
        return delivered;
    }

    // make a method called deliver that sets the attribute deliverd to true
    // do not allow the parcel to be deliverd twice

    public boolean deliver() {
        if (delivered == true) {
            // System.out.println ("It has been delievrd once");

            return false;
        }
        delivered = true;
        return true;

    }

    // get the price of delivery of the parcel

    // price
    // + 500lek(fiksed distance price )
    // + weight (50lek extra per cdo 100g extra )
    // + size (extra fees per size of box )

    public double getShippingPrice() {
        double distanceFee = BASE_DISTANCE_FEE;
        double sizeFee = 0;
        if (this.size.getVolume() > DEFAULT_VOLUME) {
            sizeFee = EXTRA_SIZE_FEE;
        }

        double weightFee = 0;
        if (this.weight > WEIGHT_FEE_INCREMENT) {
            weightFee = (this.weight % WEIGHT_FEE_INCREMENT) * WEIGHT_FEE;
        }
        return distanceFee + sizeFee + weightFee;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Parcel)) {
            return false;
        }

        Parcel objParcel = (Parcel) obj;

        return objParcel.getId().equals(this.id);
    }

    // print all the inof about the class
    @Override
    public String toString() {
        return "ID: " + this.id
                + " Weight: " + this.weight
                + " Value: " + this.value
                + " Size: " + this.size
                + " From: " + this.origin
                + " To: " + this.destination
                + " parcel deliverd: " + this.delivered
                + " shipping price: " + this.getShippingPrice();
    }

    // impementing the comparable interface
    @Override
    public int compareTo(Parcel otherParcel) {
        if (this.value > otherParcel.getValue()) {
            return -1;
        }
        if (this.value == otherParcel.getValue()) {
            return 0;
        }
        if (this.value < otherParcel.getValue()) {
            return 1;
        }

        return 0;
    }

}