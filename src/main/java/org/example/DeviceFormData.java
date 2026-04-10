package org.example;

public class DeviceFormData {
    private final String deviceType;
    private final String name;
    private final double weight;
    private final int warrantyMonths;
    private final String state;
    private final Double lengthCm;
    private final Double heightCm;
    private final Double widthCm;

    public DeviceFormData(String deviceType, String name, double weight, int warrantyMonths, String state,
                          Double lengthCm, Double heightCm, Double widthCm) {
        this.deviceType = deviceType;
        this.name = name;
        this.weight = weight;
        this.warrantyMonths = warrantyMonths;
        this.state = state;
        this.lengthCm = lengthCm;
        this.heightCm = heightCm;
        this.widthCm = widthCm;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public String getState() {
        return state;
    }

    public Double getLengthCm() {
        return lengthCm;
    }

    public Double getHeightCm() {
        return heightCm;
    }

    public Double getWidthCm() {
        return widthCm;
    }
}
