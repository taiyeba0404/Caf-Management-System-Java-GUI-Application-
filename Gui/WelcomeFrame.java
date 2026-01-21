package Gui;

import Entity.Customer;
import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    public WelcomeFrame() {
        setTitle("La Chimera Café");
        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 230, 200));

        Font titleFont = new Font("Serif", Font.BOLD, 30);
        Font labelFont = new Font("SansSerif", Font.PLAIN, 16);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        JLabel title = new JLabel("Welcome to La Chimera", SwingConstants.CENTER);
        title.setBounds(50, 30, 500, 40);
        title.setFont(titleFont);
        title.setForeground(new Color(90, 50, 30));
        add(title);

        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(120, 110, 150, 25);
        nameLabel.setFont(labelFont);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(280, 110, 200, 25);
        add(nameField);

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(120, 160, 150, 25);
        phoneLabel.setFont(labelFont);
        add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(280, 160, 200, 25);
        add(phoneField);

        JButton confirmBtn = new JButton("Confirm");
        confirmBtn.setBounds(230, 230, 140, 40);
        confirmBtn.setFont(buttonFont);
        confirmBtn.setBackground(new Color(160, 100, 60));
        confirmBtn.setForeground(Color.WHITE);
        add(confirmBtn);

        confirmBtn.addActionListener(e -> {
            Customer customer = new Customer(
                    nameField.getText(),
                    phoneField.getText()
            );
            new MenuFrame(customer);
            dispose();
        });

        setVisible(true);
    }
}
