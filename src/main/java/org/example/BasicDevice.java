package org.example;

public class BasicDevice extends AbstractDevice {
    private static int basicDevicesCreated = 0;
    private static int defaultWarrantyMonths = 24;

    public BasicDevice(String name, double weight, int warrantyPeriodMonths, String state) {
        super(name, weight, warrantyPeriodMonths, state);
        basicDevicesCreated++;
    }

    public BasicDevice(String name, double weight, String state) {
        this(name, weight, defaultWarrantyMonths, state);
    }

    public BasicDevice(String name, double weight) {
        this(name, weight, defaultWarrantyMonths, Device.DEFAULT_STATE);
    }

    public static int getBasicDevicesCreated() { return basicDevicesCreated; }

    public static int getDefaultWarrantyMonths() { return defaultWarrantyMonths; }

    public static void setDefaultWarrantyMonths(int months) {
        if (months > 0) defaultWarrantyMonths = months;
    }

    @Override
    public void displayInfo() {
        System.out.println("\nІнформація про базовий прилад:");
        System.out.println("Тип: " + getTypeDescription());
        System.out.println("Найменування: " + getName());
        System.out.println("Вага: " + getWeight() + " кг");
        System.out.println("Гарантійний термін: " + getWarrantyPeriodMonths() + " місяців");
        System.out.println("Стан: " + getState());
    }

    @Override
    public String getTypeDescription() {
        return "Базовий вимірювальний прилад";
    }
}
