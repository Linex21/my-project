package org.example;

public abstract class AbstractDevice implements Device {
    public static final String ON = "увімкнено";
    public static final String OFF = "вимкнено";
    public static final String WORKING = "справний";
    public static final String BROKEN = "несправний";

    private static int totalDevicesCreated = 0;

    private String name;
    private double weight;
    private int warrantyPeriodMonths;
    private String state;

    protected AbstractDevice(String name, double weight, int warrantyPeriodMonths, String state) {
        this.name = name;
        this.weight = weight;
        this.warrantyPeriodMonths = warrantyPeriodMonths;
        this.state = state;
        totalDevicesCreated++;
    }

    @Override
    public String getName() { return name; }

    @Override
    public void setName(String name) { this.name = name; }

    @Override
    public double getWeight() { return weight; }

    @Override
    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public int getWarrantyPeriodMonths() { return warrantyPeriodMonths; }

    @Override
    public void setWarrantyPeriodMonths(int months) { this.warrantyPeriodMonths = months; }

    @Override
    public String getState() { return state; }

    @Override
    public void setState(String state) { this.state = state; }

    @Override
    public void turnOn() {
        if (OFF.equals(state) || WORKING.equals(state)) state = ON;
    }

    @Override
    public void turnOff() {
        if (ON.equals(state)) state = OFF;
    }

    @Override
    public void breakDevice() { state = BROKEN; }

    @Override
    public void repair() {
        if (BROKEN.equals(state)) state = WORKING;
    }

    public static int getTotalDevicesCreated() { return totalDevicesCreated; }

    public static void resetTotalDevicesCounter() { totalDevicesCreated = 0; }

    @Override
    public abstract void displayInfo();

    @Override
    public abstract String getTypeDescription();
}
