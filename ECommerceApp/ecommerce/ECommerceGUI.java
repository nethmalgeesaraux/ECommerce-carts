package ecommerce;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ECommerceGUI extends JFrame {
    private JComboBox<Product> productList;
    private JTextField qtyField;
    private JTextArea cartArea;
    private ShoppingCart cart = new ShoppingCart();

    public ECommerceGUI() {
        setTitle("🛒 E-Commerce - Add to Cart");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        Product[] products = {
            new Product("Laptop", 150000),
            new Product("Smartphone", 60000),
            new Product("Headphones", 5000)
        };

        JPanel topPanel = new JPanel();
        productList = new JComboBox<>(products);
        qtyField = new JTextField(5);
        JButton addToCart = new JButton("Add to Cart");

        topPanel.add(new JLabel("Select Product:"));
        topPanel.add(productList);
        topPanel.add(new JLabel("Qty:"));
        topPanel.add(qtyField);
        topPanel.add(addToCart);

        cartArea = new JTextArea();
        cartArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(cartArea);

        JButton checkout = new JButton("Checkout");
        JButton clear = new JButton("Clear Cart");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(checkout);
        bottomPanel.add(clear);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        addToCart.addActionListener(e -> {
            try {
                Product product = (Product) productList.getSelectedItem();
                int quantity = Integer.parseInt(qtyField.getText());
                if (quantity <= 0) throw new NumberFormatException();

                cart.addItem(product, quantity);
                updateCartArea();
                qtyField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid quantity");
            }
        });

        checkout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Total = Rs. " + cart.getTotal());
        });

        clear.addActionListener(e -> {
            cart.clearCart();
            updateCartArea();
        });

        setVisible(true);
    }

    private void updateCartArea() {
        StringBuilder sb = new StringBuilder("Cart Items:\n");
        for (CartItem item : cart.getItems()) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("\nTotal: Rs. ").append(cart.getTotal());
        cartArea.setText(sb.toString());
    }
}
