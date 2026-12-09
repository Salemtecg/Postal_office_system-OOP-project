public class SpecialParcel extends Parcel{
 
    private SpecialType type;

    public SpecialParcel(String id, double weight, Address origin, Address destination, double value, Size size,SpecialType type) {

        super(id, weight, origin, destination, value, size);
        this.type = type;

    }

    public SpecialType getType() {
        return type;
    }

    @Override
    public double getShippingPrice() {
        //we get from the parent the shipping price then multiply with the 
        // "enum" to get te price for the special bois

        return super.getShippingPrice()*type.getFeeMultipier();
    }

    @Override
    public String toString() {
        
        return super.toString() + type.toString();
    }



    
    

    
    
}
