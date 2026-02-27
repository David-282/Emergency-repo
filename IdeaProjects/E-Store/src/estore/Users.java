package estore;

public class Users {
    private String name;
    private int age;
    private String phoneNumber;
    private String password;
    private String emailAddress;
    private Addresses homeAddress;


    Users(String name,int age, String phoneNumber, String password, String emailAddress, Addresses homeAddress){
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.emailAddress = emailAddress;
        this.homeAddress = homeAddress;

    }
}
