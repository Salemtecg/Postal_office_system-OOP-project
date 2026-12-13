public class Size {
    private final double height;
    private final double width;
    private final double length;

    public Size(double width, double height, double length) {
        if (height <= 0) {
            throw new IllegalArgumentException("Invalid height given");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("Invalid width given");
        }
        if (length <= 0) {
            throw new IllegalArgumentException("Invalid length given");
        }

        this.height = height;
        this.width = width;
        this.length = length;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public double getlength() {
        return length;
    }

    public double getVolume() {

        double volume = height * width * length;

        return volume;

    }
    // done so it wont print our gibberish to the consel when printed in main

    @Override
    public String toString() {
        return "" + this.height
                + "," + this.width
                + "," + this.length;
    }
}