package Gui;

import Entity.*;
import javax.swing.*;
import java.awt.*;

public class ReceiptFrame extends JFrame {

    public ReceiptFrame(Customer customer, Order order) {
        setTitle("Receipt - La Chimera");
        setSize(450, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 240, 235));

        JTextArea area = new JTextArea();
        area.setBounds(30, 30, 380, 420);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setBackground(new Color(255, 255, 245));
        area.setBorder(BorderFactory.createLineBorder(new Color(150, 120, 90)));

        area.append("La Chimera Café \n");
        area.append("------------------------------\n");
        area.append("Customer: " + customer.getName() + "\n");
        area.append("Phone: " + customer.getPhone() + "\n\n");
        area.append("Items Ordered:\n");

        for (Product p : order.getItems()) {
            area.append("- " + p.getName() + " : " + p.getPrice() + " Tk\n");
        }

        area.append("\nTotal Bill: " + order.getTotal() + " Tk\n");
        area.append("\nThank you for visiting La Chimera!");

        add(area);
        setVisible(true);
    }
}
