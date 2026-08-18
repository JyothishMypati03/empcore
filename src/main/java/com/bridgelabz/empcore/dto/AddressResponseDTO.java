package com.bridgelabz.empcore.dto;

public class AddressResponseDTO {

    private Long id;
    private Long employeeId;
    private String houseNumber;
    private String street;
    private String city;
    private String state;
    private String pincode;

    public AddressResponseDTO() {
    }

    public AddressResponseDTO(Long id,
                              Long employeeId,
                              String houseNumber,
                              String street,
                              String city,
                              String state,
                              String pincode) {
        this.id = id;
        this.employeeId = employeeId;
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
}