package com.pluralsight;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        ArrayList<Asset> myAssets = new ArrayList<>();


        myAssets.add(new House("Primary Residence", "2020-03-23", 400000, "100 Grand Ave", 2, 2500, 8000));
        myAssets.add(new Vehicle("Work Truck", "2022-08-01", 45000, "Ford F-150", 2021, 40000));


        for (Asset a : myAssets) {
            System.out.println("Description: " + a.getDescription());
            System.out.println("Value: $" + a.getValue());
        }
    }
}







