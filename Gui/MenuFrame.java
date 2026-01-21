package Gui;

import Entity.*;
import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    private Order order = new Order();

    public MenuFrame(Customer customer) {
        setTitle("La Chimera Menu");
        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(235, 220, 200));

        Font headerFont = new Font("Serif", Font.BOLD, 26);
        Font itemFont = new Font("SansSerif", Font.PLAIN, 14);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 14);

        JLabel menuTitle = new JLabel("La Chimera Menu", SwingConstants.CENTER);
        menuTitle.setBounds(50, 30, 500, 40);
        menuTitle.setFont(headerFont);
        menuTitle.setForeground(new Color(80, 40, 20));
        add(menuTitle);

        Product espresso = new Product("Espresso", 150);
        Product latte = new Product("Latte", 200);
        Product cake = new Product("Chocolate Cake", 250);

        JComboBox<Product> coffeeBox = new JComboBox<>();
        coffeeBox.addItem(espresso);
        coffeeBox.addItem(latte);
        coffeeBox.setBounds(80, 100, 200, 30);
        coffeeBox.setFont(itemFont);
        add(coffeeBox);

        JButton addCoffee = new JButton("Add Coffee");
        addCoffee.setBounds(320, 100, 180, 30);
        addCoffee.setFont(buttonFont);
        addCoffee.setBackground(new Color(120, 80, 50));
        addCoffee.setForeground(Color.WHITE);
        add(addCoffee);

        JComboBox<Product> cakeBox = new JComboBox<>();
        cakeBox.addItem(cake);
        cakeBox.setBounds(80, 150, 200, 30);
        cakeBox.setFont(itemFont);
        add(cakeBox);

        JButton addCake = new JButton("Add Cake");
        addCake.setBounds(320, 150, 180, 30);
        addCake.setFont(buttonFont);
        addCake.setBackground(new Color(120, 80, 50));
        addCake.setForeground(Color.WHITE);
        add(addCake);

        JButton billBtn = new JButton("Generate Bill");
        billBtn.setBounds(200, 230, 200, 40);
        billBtn.setFont(buttonFont);
        billBtn.setBackground(new Color(60, 120, 90));
        billBtn.setForeground(Color.WHITE);
        add(billBtn);

        addCoffee.addActionListener(e ->
                order.addItem((Product) coffeeBox.getSelectedItem())
        );

        addCake.addActionListener(e ->
                order.addItem((Product) cakeBox.getSelectedItem())
        );

        billBtn.addActionListener(e -> {
            new ReceiptFrame(customer, order);
            dispose();
        });

        setVisible(true);
    }
}
