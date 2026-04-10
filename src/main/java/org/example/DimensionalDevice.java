package org.example;

public class DimensionalDevice extends BasicDevice implements SizedDevice {
    private double lengthCm;
    private double heightCm;
    private double widthCm;

    public DimensionalDevice(String name, double weight, int warrantyPeriodMonths, String state,
                             double lengthCm, double heightCm, double widthCm) {
        super(name, weight, warrantyPeriodMonths, state);
        this.lengthCm = lengthCm;
        this.heightCm = heightCm;
        this.widthCm = widthCm;
    }

    public DimensionalDevice(String name, double weight, String state,
                             double lengthCm, double heightCm, double widthCm) {
        super(name, weight, state);
        this.lengthCm = lengthCm;
        this.heightCm = heightCm;
        this.widthCm = widthCm;
    }

    public double getLengthCm() { return lengthCm; }
    public void setLengthCm(double lengthCm) { this.lengthCm = lengthCm; }

    public double getHeightCm() { return heightCm; }
    public void setHeightCm(double heightCm) { this.heightCm = heightCm; }

    public double getWidthCm() { return widthCm; }
    public void setWidthCm(double widthCm) { this.widthCm = widthCm; }

    @Override
    public void displayInfo() {
        System.out.println("\nІнформація про габаритний прилад:");
        System.out.println("Тип: " + getTypeDescription());
        System.out.println("Найменування: " + getName());
        System.out.println("Вага: " + getWeight() + " кг");
        System.out.println("Гарантія: " + getWarrantyPeriodMonths() + " міс");
        System.out.println("Стан: " + getState());
        System.out.println("Габарити (Д×В×Ш): " +
                lengthCm + "×" + heightCm + "×" + widthCm + " см");
    }

    @Override
    public String getTypeDescription() {
        return "Габаритний вимірювальний прилад";
    }
}
