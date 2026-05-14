package com.pluralsight;

public class House extends Asset {
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, double originalCost) {
        super(description, dateAcquired, originalCost);
    }

    public double getValue() {
        double pricePerSquareFoot = 0;

        return (pricePerSquareFoot * squareFoot) + (0.25 * lotSize);
    }

    }







