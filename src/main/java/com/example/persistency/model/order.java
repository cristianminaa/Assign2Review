package com.example.persistency.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

public class order {

    // Payment Details
    private String cardName;
    private String cardNumber;
    private String expiry;
    private String cvv;
    private double total;

    // Address
    private boolean useExistingAddress;
    private String newAddress;


    private List<Long> bookIds;
    private List<Integer> quantities;


    // Constructors
    public order() {
    }

    // Getters and Setters
    public List<Long> getBookIds() {return bookIds;}
    public void setBookIds(List<Long> bookIds) {}

    public List<Integer> getQuantities() {return quantities;}
    public void setQuantities(List<Integer> quantities) {}

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {}

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiry() {
        return expiry;
    }

    public void setExpiry(String expiry) {
        this.expiry = expiry;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public boolean isUseExistingAddress() {
        return useExistingAddress;
    }

    public void setUseExistingAddress(boolean useExistingAddress) {
        this.useExistingAddress = useExistingAddress;
    }

    public String getNewAddress() {
        return newAddress;
    }

    public void setNewAddress(String newAddress) {
        this.newAddress = newAddress;
    }

    @Override
    public String toString() {
        return "OrderForm{" +
                "cardName='" + cardName + '\'' +
                ", cardNumber='" + cardNumber + '\'' +
                ", expiry='" + expiry + '\'' +
                ", cvv='" + cvv + '\'' +
                ", useExistingAddress=" + useExistingAddress +
                ", newAddress='" + newAddress + '\'' +
                '}';
    }
}
