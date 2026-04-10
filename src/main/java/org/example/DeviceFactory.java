package org.example;

public class DeviceFactory {
    private static final String BASIC_TYPE = "Базовий";

    public AbstractDevice createDevice(DeviceFormData data) {
        validateName(data.getName());

        if (BASIC_TYPE.equals(data.getDeviceType())) {
            return new BasicDevice(
                    data.getName(),
                    data.getWeight(),
                    data.getWarrantyMonths(),
                    data.getState()
            );
        }

        validateDimensions(data);
        return new DimensionalDevice(
                data.getName(),
                data.getWeight(),
                data.getWarrantyMonths(),
                data.getState(),
                data.getLengthCm(),
                data.getHeightCm(),
                data.getWidthCm()
        );
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Введіть назву приладу!");
        }
    }

    private void validateDimensions(DeviceFormData data) {
        if (data.getLengthCm() == null || data.getHeightCm() == null || data.getWidthCm() == null) {
            throw new IllegalArgumentException("Для габаритного приладу введіть усі габарити!");
        }
    }
}
