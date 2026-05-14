package com.pluralsight;

public class Vehicle extends Asset {
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost,
                   String makeModel, int year, int odometer) {

        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public double getValue() {
        double value = getOriginalCost();
        int currentYear = 2026;
        int age = currentYear - this.year;


        if (age <= 3) {

        } else if (age <= 6) {

        } else if (age <= 10) {

        } else {
            value = 1000.00;
        }


        boolean isReliableBrand = makeModel.toLowerCase().contains("honda") ||
                makeModel.toLowerCase().contains("toyota");

        if (this.odometer > 100000 && !isReliableBrand) {

        }

        return value;
    }

}
