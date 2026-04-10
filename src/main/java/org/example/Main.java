package org.example;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        AbstractDevice.resetTotalDevicesCounter();

        AbstractDevice dev1 = new BasicDevice("Мультиметр", 0.55, AbstractDevice.WORKING);
        AbstractDevice dev2 = new DimensionalDevice(
                "Осцилограф", 3.2, AbstractDevice.OFF,
                38, 18, 12
        );

        System.out.println("\nВикористання віртуальних методів");
        System.out.println("Тип dev1: " + dev1.getTypeDescription());
        System.out.println("Тип dev2: " + dev2.getTypeDescription());

        dev1.displayInfo();
        dev2.displayInfo();

        System.out.println("\nКерування станами");
        dev1.turnOn();
        dev2.turnOn();
        dev1.displayInfo();
        dev2.displayInfo();

        dev2.breakDevice();
        dev2.displayInfo();
        dev2.repair();
        dev2.displayInfo();

        System.out.println("\nСтатичні дані і методи");
        System.out.println("Всього створено приладів: " + AbstractDevice.getTotalDevicesCreated());
        System.out.println("Всього базових приладів: " + BasicDevice.getBasicDevicesCreated());
        System.out.println("Типова гарантія (міс): " + BasicDevice.getDefaultWarrantyMonths());
        BasicDevice.setDefaultWarrantyMonths(36);
        System.out.println("Оновлена типова гарантія (міс): " + BasicDevice.getDefaultWarrantyMonths());

        AbstractDevice dev3 = new BasicDevice("Термометр", 0.08, AbstractDevice.WORKING);
        dev3.displayInfo();
        System.out.println("Оновлений лічильник приладів: " + AbstractDevice.getTotalDevicesCreated());

        System.out.println("\nПеревірка DEFAULT_STATE");
        AbstractDevice dev4 = new BasicDevice("Вольтметр", 0.3);
        dev4.displayInfo();
        System.out.println("Стан за замовчуванням: " + dev4.getState());
        System.out.println("Константа DEFAULT_STATE: " + Device.DEFAULT_STATE);

        System.out.println("\n\n========== РОБОТА З LINKEDLIST ==========");

        DeviceListManager listManager = new DeviceListManager();
        AbstractDevice dev5 = new BasicDevice("Амперметр", 0.25, AbstractDevice.WORKING);

        System.out.println("\n1. Додавання елементів у початок списку:");
        listManager.addToBeginning(dev1);
        listManager.addToBeginning(dev2);
        listManager.addToBeginning(dev3);
        listManager.addToBeginning(dev4);
        listManager.addToBeginning(dev5);
        System.out.println("Додано 5 приладів. Розмір: " + listManager.size());

        System.out.println("\n2. Отримання елемента за індексом:");
        listManager.getElementAt(0).displayInfo();
        listManager.getElementAt(1).displayInfo();
        listManager.getElementAt(2).displayInfo();

        System.out.println("\n3. Підрахунок елементів за атрибутом:");
        int countByState = listManager.countByAttribute(AbstractDevice::getState, AbstractDevice.WORKING);
        System.out.println("Кількість 'справних': " + countByState);

        int countByWeight = listManager.countByAttribute(AbstractDevice::getWeight, 0.55);
        System.out.println("Кількість з вагою 0.55 кг: " + countByWeight);

        int countByName = listManager.countByAttribute(AbstractDevice::getName, "Мультиметр");
        System.out.println("Кількість 'Мультиметр': " + countByName);

        System.out.println("\n4. Перевірка наявності:");
        System.out.println("dev1 в списку: " + listManager.contains(dev1));
        System.out.println("dev2 в списку: " + listManager.contains(dev2));

        AbstractDevice dev9 = new BasicDevice("Новий прилад", 1.0, AbstractDevice.WORKING);
        System.out.println("dev9 в списку: " + listManager.contains(dev9));

        System.out.println("\n5. Фільтрація:");
        LinkedList<AbstractDevice> workingDevices =
                listManager.filterByAttribute(AbstractDevice::getState, AbstractDevice.WORKING);

        System.out.println("Робочі прилади: " + workingDevices.size());

        LinkedList<AbstractDevice> devicesByName =
                listManager.filterByAttribute(AbstractDevice::getName, "Мультиметр");

        System.out.println("З назвою 'Мультиметр': " + devicesByName.size());

        System.out.println("\n6. Сортування:");
        listManager.sortByAttribute(AbstractDevice::getWeight);
        listManager.displayAll();

        listManager.sortByAttribute(AbstractDevice::getName);
        listManager.displayAll();

        listManager.sortByAttribute(AbstractDevice::getWarrantyPeriodMonths);
        listManager.displayAll();
    }
}
