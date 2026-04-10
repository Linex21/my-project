package org.example;

public interface Device {
    String DEFAULT_STATE = AbstractDevice.OFF;

    String getName();
    void setName(String name);
    double getWeight();
    void setWeight(double weight);
    int getWarrantyPeriodMonths();
    void setWarrantyPeriodMonths(int months);

    String getState();
    void setState(String state);
    void turnOn();
    void turnOff();
    void breakDevice();
    void repair();

    void displayInfo();
    String getTypeDescription();
}
