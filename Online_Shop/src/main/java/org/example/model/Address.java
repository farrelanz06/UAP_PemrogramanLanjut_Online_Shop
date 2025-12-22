package org.example.model;

public class Address {

    private String label;      // Home, Kost, Office
    private String fullAddress;

    public Address(String label, String fullAddress) {
        this.label = label;
        this.fullAddress = fullAddress;
    }

    public String getLabel() {
        return label;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }

    @Override
    public String toString() {
        return label + " - " + fullAddress;
    }
}
