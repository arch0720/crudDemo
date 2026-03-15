package com.example.crudDemo.practice;

import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;

public class Employee {
    private String name;
    private String email;

    private Address address;


    public Employee(String name, String email, Address address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

}

class Address{
    private int id;
    private String location;
    private String city;
    private String pinCode;

    public Address(int id, String location, String city, String pinCode) {
        this.id = id;
        this.location = location;
        this.city = city;
        this.pinCode = pinCode;
    }

    public String getPinCode() {
        return pinCode;
    }
}
