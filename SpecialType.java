public enum SpecialType {

    FOOD_ITEM("Food item",1.25),
    LUXURY_ITEM("Luxury item",1.5),
    HAZARDOUS_ITEM("Hazardous item",1.15),
    FRAGILE_ITEM("Fragile item",1.20);



    private String type;
    private double feeMultipier;

    private  SpecialType(String type, double feeMultipier){

        this.type = type;
        this.feeMultipier = feeMultipier;

    }

    public String getType() {
        return type;
    }

    public double getFeeMultipier() {
        return feeMultipier;
    }

    @Override
    public String toString() {

        return "Type : " + this.type + " Fee multipyer: " + feeMultipier;
    }

}
