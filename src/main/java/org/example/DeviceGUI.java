package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.LinkedList;

public class DeviceGUI extends JFrame {
    private DeviceListManager listManager;
    private DeviceFactory deviceFactory;
    private DefaultTableModel tableModel;
    private JTable deviceTable;
    private JTextField nameField, weightField, warrantyField;
    private JTextField lengthField, heightField, widthField;
    private JComboBox<String> deviceTypeCombo, stateCombo;
    private JTextArea infoArea;
    private JLabel totalDevicesLabel, basicDevicesLabel;

    public DeviceGUI() {
        AbstractDevice.resetTotalDevicesCounter();
        listManager = new DeviceListManager();
        deviceFactory = new DeviceFactory();
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Керування вимірювальними приладами");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Панель створення приладу
        JPanel createPanel = createDeviceCreationPanel();
        
        // Панель списку приладів
        JPanel listPanel = createDeviceListPanel();
        
        // Панель інформації та керування
        JPanel controlPanel = createControlPanel();

        // Розміщення панелей
        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createPanel, listPanel);
        mainSplit.setDividerLocation(350);
        mainSplit.setResizeWeight(0.3);

        JSplitPane bottomSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, mainSplit, controlPanel);
        bottomSplit.setDividerLocation(400);
        bottomSplit.setResizeWeight(0.6);

        add(bottomSplit, BorderLayout.CENTER);

        // Статистика
        JPanel statsPanel = new JPanel(new FlowLayout());
        totalDevicesLabel = new JLabel("Всього приладів: 0");
        basicDevicesLabel = new JLabel("Базових приладів: 0");
        statsPanel.add(totalDevicesLabel);
        statsPanel.add(basicDevicesLabel);
        add(statsPanel, BorderLayout.SOUTH);

        setSize(1000, 700);
        setLocationRelativeTo(null);
        updateStatistics();
    }

    private JPanel createDeviceCreationPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Створення нового приладу"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Тип приладу
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Тип приладу:"), gbc);
        gbc.gridx = 1;
        deviceTypeCombo = new JComboBox<>(new String[]{"Базовий", "Габаритний"});
        panel.add(deviceTypeCombo, gbc);

        // Назва
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Назва:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        panel.add(nameField, gbc);

        // Вага
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Вага (кг):"), gbc);
        gbc.gridx = 1;
        weightField = new JTextField(15);
        panel.add(weightField, gbc);

        // Гарантія
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Гарантія (міс):"), gbc);
        gbc.gridx = 1;
        warrantyField = new JTextField(15);
        warrantyField.setText("24");
        panel.add(warrantyField, gbc);

        // Стан
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Стан:"), gbc);
        gbc.gridx = 1;
        stateCombo = new JComboBox<>(new String[]{
            AbstractDevice.WORKING, AbstractDevice.OFF, AbstractDevice.ON, AbstractDevice.BROKEN
        });
        panel.add(stateCombo, gbc);

        // Габарити (тільки для габаритних приладів)
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("Довжина (см):"), gbc);
        gbc.gridx = 1;
        lengthField = new JTextField(15);
        panel.add(lengthField, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(new JLabel("Висота (см):"), gbc);
        gbc.gridx = 1;
        heightField = new JTextField(15);
        panel.add(heightField, gbc);

        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(new JLabel("Ширина (см):"), gbc);
        gbc.gridx = 1;
        widthField = new JTextField(15);
        panel.add(widthField, gbc);

        // Кнопка створення
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton createButton = new JButton("Створити прилад");
        createButton.addActionListener(e -> createDevice());
        panel.add(createButton, gbc);

        return panel;
    }

    private JPanel createDeviceListPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Список приладів"));

        String[] columnNames = {"№", "Тип", "Назва", "Вага (кг)", "Гарантія", "Стан"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        deviceTable = new JTable(tableModel);
        deviceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        deviceTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = deviceTable.getSelectedRow();
                if (selectedRow >= 0) {
                    displayDeviceInfo(selectedRow);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(deviceTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Панель кнопок для списку
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton sortByNameButton = new JButton("Сортувати за назвою");
        sortByNameButton.addActionListener(e -> {
            listManager.sortByAttribute(AbstractDevice::getName);
            refreshTable();
        });
        
        JButton sortByWeightButton = new JButton("Сортувати за вагою");
        sortByWeightButton.addActionListener(e -> {
            listManager.sortByAttribute(AbstractDevice::getWeight);
            refreshTable();
        });
        
        JButton filterWorkingButton = new JButton("Фільтр: Справні");
        filterWorkingButton.addActionListener(e -> {
            LinkedList<AbstractDevice> working = listManager.filterByAttribute(
                AbstractDevice::getState, AbstractDevice.WORKING);
            showFilteredDevices(working);
        });
        
        JButton showAllButton = new JButton("Показати всі");
        showAllButton.addActionListener(e -> refreshTable());

        buttonPanel.add(sortByNameButton);
        buttonPanel.add(sortByWeightButton);
        buttonPanel.add(filterWorkingButton);
        buttonPanel.add(showAllButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Інформація та керування"));

        // Область інформації
        infoArea = new JTextArea(8, 40);
        infoArea.setEditable(false);
        infoArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane infoScroll = new JScrollPane(infoArea);
        panel.add(infoScroll, BorderLayout.CENTER);

        // Панель кнопок керування
        JPanel controlButtons = new JPanel(new GridLayout(2, 2, 5, 5));
        
        JButton turnOnButton = new JButton("Увімкнути");
        turnOnButton.addActionListener(e -> controlDeviceState(device -> device.turnOn()));
        
        JButton turnOffButton = new JButton("Вимкнути");
        turnOffButton.addActionListener(e -> controlDeviceState(device -> device.turnOff()));
        
        JButton breakButton = new JButton("Зламати");
        breakButton.addActionListener(e -> controlDeviceState(device -> device.breakDevice()));
        
        JButton repairButton = new JButton("Ремонтувати");
        repairButton.addActionListener(e -> controlDeviceState(device -> device.repair()));

        controlButtons.add(turnOnButton);
        controlButtons.add(turnOffButton);
        controlButtons.add(breakButton);
        controlButtons.add(repairButton);

        panel.add(controlButtons, BorderLayout.SOUTH);

        return panel;
    }

    private void createDevice() {
        try {
            DeviceFormData formData = readDeviceFormData();
            AbstractDevice device = deviceFactory.createDevice(formData);
            addDeviceAndRefreshUi(device);
            showSuccessMessage();
        } catch (NumberFormatException e) {
            showErrorMessage("Помилка введення числових значень!");
        } catch (IllegalArgumentException e) {
            showErrorMessage(e.getMessage());
        } catch (Exception e) {
            showErrorMessage("Помилка: " + e.getMessage());
        }
    }

    private DeviceFormData readDeviceFormData() {
        String deviceType = (String) deviceTypeCombo.getSelectedItem();
        String name = nameField.getText().trim();
        double weight = Double.parseDouble(weightField.getText());
        int warranty = Integer.parseInt(warrantyField.getText());
        String state = (String) stateCombo.getSelectedItem();

        if ("Базовий".equals(deviceType)) {
            return new DeviceFormData(deviceType, name, weight, warranty, state, null, null, null);
        }

        double length = Double.parseDouble(lengthField.getText());
        double height = Double.parseDouble(heightField.getText());
        double width = Double.parseDouble(widthField.getText());
        return new DeviceFormData(deviceType, name, weight, warranty, state, length, height, width);
    }

    private void addDeviceAndRefreshUi(AbstractDevice device) {
        listManager.addToBeginning(device);
        refreshTable();
        updateStatistics();
        clearFields();
    }

    private void showSuccessMessage() {
        JOptionPane.showMessageDialog(this, "Прилад успішно створено!", "Успіх",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Помилка", JOptionPane.ERROR_MESSAGE);
    }

    private void controlDeviceState(java.util.function.Consumer<AbstractDevice> action) {
        int selectedRow = deviceTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Виберіть прилад зі списку!", "Помилка", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        AbstractDevice device = listManager.getElementAt(selectedRow);
        action.accept(device);
        refreshTable();
        displayDeviceInfo(selectedRow);
    }

    private void displayDeviceInfo(int index) {
        if (index < 0 || index >= listManager.size()) return;

        AbstractDevice device = listManager.getElementAt(index);
        StringBuilder info = new StringBuilder();
        info.append("=== Інформація про прилад ===\n\n");
        info.append("Тип: ").append(device.getTypeDescription()).append("\n");
        info.append("Назва: ").append(device.getName()).append("\n");
        info.append("Вага: ").append(device.getWeight()).append(" кг\n");
        info.append("Гарантія: ").append(device.getWarrantyPeriodMonths()).append(" міс\n");
        info.append("Стан: ").append(device.getState()).append("\n");

        if (device instanceof DimensionalDevice) {
            DimensionalDevice dimDevice = (DimensionalDevice) device;
            info.append("Габарити: ").append(dimDevice.getLengthCm())
                .append("×").append(dimDevice.getHeightCm())
                .append("×").append(dimDevice.getWidthCm()).append(" см\n");
        }

        infoArea.setText(info.toString());
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < listManager.size(); i++) {
            AbstractDevice device = listManager.getElementAt(i);
            String type = device instanceof DimensionalDevice ? "Габаритний" : "Базовий";
            tableModel.addRow(new Object[]{
                i + 1,
                type,
                device.getName(),
                String.format("%.2f", device.getWeight()),
                device.getWarrantyPeriodMonths(),
                device.getState()
            });
        }
    }

    private void showFilteredDevices(LinkedList<AbstractDevice> devices) {
        tableModel.setRowCount(0);
        for (int i = 0; i < devices.size(); i++) {
            AbstractDevice device = devices.get(i);
            String type = device instanceof DimensionalDevice ? "Габаритний" : "Базовий";
            tableModel.addRow(new Object[]{
                i + 1,
                type,
                device.getName(),
                String.format("%.2f", device.getWeight()),
                device.getWarrantyPeriodMonths(),
                device.getState()
            });
        }
    }

    private void updateStatistics() {
        totalDevicesLabel.setText("Всього приладів: " + AbstractDevice.getTotalDevicesCreated());
        basicDevicesLabel.setText("Базових приладів: " + BasicDevice.getBasicDevicesCreated());
    }

    private void clearFields() {
        nameField.setText("");
        weightField.setText("");
        warrantyField.setText("24");
        lengthField.setText("");
        heightField.setText("");
        widthField.setText("");
        stateCombo.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new DeviceGUI().setVisible(true);
        });
    }
}

