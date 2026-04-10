package org.example;
public interface SizedDevice extends Device {
    // Реалізація у класі DimensionalDevice
    double getLengthCm(); // довжина приладу
    void setLengthCm(double lengthCm);
    double getHeightCm(); // висота приладу
    void setHeightCm(double heightCm);
    double getWidthCm(); // ширина приладу
    void setWidthCm(double widthCm);
}