package estore;

public class Customers extends Users {


    private BillingInformation billingInfo;
    private ShoppingCart shoppingCart;
    Customers(String name, int age, String phoneNumber, String password, String emailAddress,Addresses homeAddress, BillingInformation billingInfo) {
        super(name, age, phoneNumber, password, emailAddress, homeAddress);
        this.billingInfo =billingInfo;
        this.shoppingCart = new ShoppingCart();
    }
}
