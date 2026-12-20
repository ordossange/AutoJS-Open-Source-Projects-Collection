package ug.autoexpress.finalassesment.models;

public class Customer {

    private int customerId;
    private String firstName;
    private String lastname;
    private String phone;
    private String email;
    private String address;
    private String customerType;

    // Constructor for registering a new customer
    public Customer(String firstName, String lastname,
                    String phone, String email,
                    String address, String customerType) {

        this.firstName = firstName;
        this.lastname = lastname;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.customerType = customerType;
    }

    // Constructor for retrieving an existing customer
    public Customer(int customerId, String firstName, String lastname,
                    String phone, String email,
                    String address, String customerType) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.lastname = lastname;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.customerType = customerType;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastname() {
        return lastname;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getCustomerType() {
        return customerType;
    }
}