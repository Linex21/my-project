package org.example;

import java.util.LinkedList;
import java.util.Comparator;
import java.util.function.Function;

public class DeviceListManager {

    private LinkedList<AbstractDevice> devices;

    public DeviceListManager() {
        this.devices = new LinkedList<>();
    }

    public void addToBeginning(AbstractDevice device) {
        devices.addFirst(device);
    }

    public AbstractDevice getElementAt(int index) {
        if (index < 0 || index >= devices.size())
            throw new IndexOutOfBoundsException("Індекс " + index + " недійсний");
        return devices.get(index);
    }

    public <T> int countByAttribute(Function<AbstractDevice, T> extractor, T value) {
        int count = 0;
        for (AbstractDevice d : devices) {
            T attr = extractor.apply(d);
            if (value == null ? attr == null : value.equals(attr)) count++;
        }
        return count;
    }

    public boolean contains(AbstractDevice device) {
        return devices.contains(device);
    }

    public <T> LinkedList<AbstractDevice> filterByAttribute(Function<AbstractDevice, T> extractor, T value) {
        LinkedList<AbstractDevice> result = new LinkedList<>();
        for (AbstractDevice d : devices) {
            if (value.equals(extractor.apply(d))) result.add(d);
        }
        return result;
    }

    public <T extends Comparable<T>> void sortByAttribute(Function<AbstractDevice, T> extractor) {
        devices.sort(Comparator.comparing(extractor));
    }

    public int size() {
        return devices.size();
    }

    public void displayAll() {
        System.out.println("\n=== Список приладів (" + devices.size() + ") ===");
        for (int i = 0; i < devices.size(); i++) {
            System.out.println("\n[" + i + "]");
            devices.get(i).displayInfo();
        }
    }
}
