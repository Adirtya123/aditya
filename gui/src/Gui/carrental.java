package Gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class carrental extends JFrame {
    private DefaultListModel<String> availableCars = new DefaultListModel<>();
    private DefaultListModel<String> rentedCars = new DefaultListModel<>();
    private JList<String> listAvailable = new JList<>(availableCars);
    private JList<String> listRented = new JList<>(rentedCars);
    private JTextField carInput = new JTextField(15);

    public carrental() {
        setTitle("Car Rental Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 350);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Car Name:"));
        topPanel.add(carInput);
        JButton addButton = new JButton("Add Car");
        JButton rentButton = new JButton("Rent Selected");
        JButton returnButton = new JButton("Return Selected");
        topPanel.add(addButton);
        topPanel.add(rentButton);
        topPanel.add(returnButton);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2));
        centerPanel.add(new JScrollPane(listAvailable));
        centerPanel.add(new JScrollPane(listRented));
        add(centerPanel, BorderLayout.CENTER);

        // Action listeners
        addButton.addActionListener(e -> {
            String carName = carInput.getText().trim();
            if (!carName.isEmpty() && !availableCars.contains(carName)) {
                availableCars.addElement(carName);
                carInput.setText("");
            }
        });

        rentButton.addActionListener(e -> {
            String selected = listAvailable.getSelectedValue();
            if (selected != null) {
                availableCars.removeElement(selected);
                rentedCars.addElement(selected);
            }
        });

        returnButton.addActionListener(e -> {
            String selected = listRented.getSelectedValue();
            if (selected != null) {
                rentedCars.removeElement(selected);
                availableCars.addElement(selected);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(carrental::new);
    }
}
