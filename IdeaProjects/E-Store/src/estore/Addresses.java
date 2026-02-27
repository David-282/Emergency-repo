package estore;

public class Addresses {
    private String cityName;
    private String countryName;
    private String houseNumber;
    private String street;
    private String state;

    public Addresses(String cityName, String countryName, String street, String houseNumber, String state) {
        this.cityName = cityName;
        this.countryName = countryName;
        this.street = street;
        this.houseNumber = houseNumber;
        this.state = state;
    }
}
