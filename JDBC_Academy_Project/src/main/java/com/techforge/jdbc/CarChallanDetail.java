package com.techforge.jdbc;

public class CarChallanDetail {
    private String brand;
    private int vehicleId;
    private String chaisNumber;
    private int totalNoOfChallan;
    private String challanCategory;
    private double challanCategoryAmount;
    private double totalAmount;
    private String vehicleOwnerName;
    private String vehicleOwnerNumber;

    public CarChallanDetail(
            String brand,
            int vehicleId,
            String chaisNumber,
            int totalNoOfChallan,
            String challanCategory,
            double challanCategoryAmount,
            double totalAmount,
            String vehicleOwnerName,
            String vehicleOwnerNumber) {
        this.brand = brand;
        this.vehicleId = vehicleId;
        this.chaisNumber = chaisNumber;
        this.totalNoOfChallan = totalNoOfChallan;
        this.challanCategory = challanCategory;
        this.challanCategoryAmount = challanCategoryAmount;
        this.totalAmount = totalAmount;
        this.vehicleOwnerName = vehicleOwnerName;
        this.vehicleOwnerNumber = vehicleOwnerNumber;
    }

    public String getBrand() {
        return brand;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getChaisNumber() {
        return chaisNumber;
    }

    public int getTotalNoOfChallan() {
        return totalNoOfChallan;
    }

    public String getChallanCategory() {
        return challanCategory;
    }

    public double getChallanCategoryAmount() {
        return challanCategoryAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getVehicleOwnerName() {
        return vehicleOwnerName;
    }

    public String getVehicleOwnerNumber() {
        return vehicleOwnerNumber;
    }

    @Override
    public String toString() {
        return String.format(
                "Vehicle_id: %d | Brand: %s | Chais_number: %s | " +
                        "Total_no_of_challan: %d | Challan_category: %s | " +
                        "Challan_category_amount: %.2f | Total_amount: %.2f | " +
                        "Owner: %s (%s)",
                vehicleId,
                brand,
                chaisNumber,
                totalNoOfChallan,
                challanCategory,
                challanCategoryAmount,
                totalAmount,
                vehicleOwnerName,
                vehicleOwnerNumber);
    }
}