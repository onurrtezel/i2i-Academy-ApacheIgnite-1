package com.i2i.academy.ignite.model;

import java.io.Serializable;

public class Subscriber implements Serializable {
    private static final long serialVersionUID = 1L;

    private String customerId;
    private double dataUsage;
    private int smsUsage;
    private int callUsage;

    // Default Constructor
    public Subscriber() {
    }

    // Parameterized Constructor
    public Subscriber(String customerId, double dataUsage, int smsUsage, int callUsage) {
        this.customerId = customerId;
        this.dataUsage = dataUsage;
        this.smsUsage = smsUsage;
        this.callUsage = callUsage;
    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public double getDataUsage() {
        return dataUsage;
    }

    public void setDataUsage(double dataUsage) {
        this.dataUsage = dataUsage;
    }

    public int getSmsUsage() {
        return smsUsage;
    }

    public void setSmsUsage(int smsUsage) {
        this.smsUsage = smsUsage;
    }

    public int getCallUsage() {
        return callUsage;
    }

    public void setCallUsage(int callUsage) {
        this.callUsage = callUsage;
    }

    @Override
    public String toString() {
        return "Subscriber{" +
                "customerId='" + customerId + '\'' +
                ", dataUsage=" + dataUsage + " GB" +
                ", smsUsage=" + smsUsage +
                ", callUsage=" + callUsage + " min" +
                '}';
    }
}
