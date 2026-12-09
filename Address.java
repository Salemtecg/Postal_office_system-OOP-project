
public class Address{
    private final String state;
    private final String city;
    private final String postal_code;
    private String street_name;
    private String house_number;

    

    public  Address( String state,String city, String postal_code, String street_name,String house_number){
    if(state == null || state.isBlank()){
        throw new IllegalArgumentException("Invalid state given");
    }
     if(city == null || city.isBlank()){
        throw new IllegalArgumentException("Invalid city given");
    }
     if(postal_code == null || postal_code.isBlank()){
        throw new IllegalArgumentException("Invalid postal_code given");
    }
        
        this.state = state;
        this.city = city;
        this.postal_code = postal_code;
        this.street_name = street_name;
        this.house_number = house_number;

        
    }



    public String getState() {
        return state;
    }



    public String getCity() {
        return city;
    }



    public String getPostal_code() {
        return postal_code;
    }



    public String getStreet_name() {
        return street_name;
    }



    public String getHouse_number() {
        return house_number;
    }

    public void setHouse_number(String house_number) {
        this.house_number = house_number;
    }

    public void setStreet_name(String street_name) {
        this.street_name = street_name;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null){
            return false;
        }
        if(!(obj instanceof Address)){
            return false;
        }
        
        Address objAddress = (Address)obj;
        
        //done this way to avoid checking each feild individualy
        return objAddress.toString().equals(this.toString());

        
    }
//done so it wont print our gibberish to the consel when printed in main
    @Override
    public String toString() {
        return ""+ this.state 
        + "," + this.city 
        + "," + this.postal_code 
        + "," + this.street_name 
        +","+ this.house_number;
    }
}




