package estore;

public class BillingInformation {
    private String name;
    private String phoneNumber;
    private CreditCardInformation creditCardInformation;
    private Addresses deliveryAddress;

     BillingInformation(String name, Addresses deliveryAddress, String phoneNumber, CreditCardInformation creditCardInformation) {
        this.name = name;
        this.deliveryAddress = deliveryAddress;
        this.phoneNumber = phoneNumber;
        this.creditCardInformation = creditCardInformation;
     }



}
