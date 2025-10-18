package KassaSystem;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
public class Frames  {
    JFrame frame;
    JTextArea receipt;
    JLabel inputProductName;
    JButton removeButton;
    JButton addToReceiptButton;
    JButton payButton;
    JTextArea inputCount;
    JLabel label;
    JLabel totalPrice;
    ArrayList<JButton> productButton = new ArrayList<>();

    
    public Frames(ArrayList<Product> productList) { // Tar emot listan för alla produkter från CashRegister/ProductDatabase
        frame = new JFrame("IOT25 POS");
                                                    // och kallar alla metoder för att skapa ytor/kanppar i frames, körs från CashRegister rad 40
        createReceiptArea();
        createQuickButtonsArea(productList);
        createAddArea();
        // Skapar huvud fönstret
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.add(inputProductName);
        frame.add(label);
        frame.add(inputCount);
        frame.add(totalPrice);
        frame.add(addToReceiptButton);
        frame.add(payButton);
    }

    // Skapar kvitto delen
    private void createReceiptArea() {
        receipt = new JTextArea();
        receipt.setSize(400, 400);
        receipt.setLineWrap(true);
        receipt.setEditable(false);
        receipt.setVisible(true);
        receipt.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(receipt);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scroll.setBounds(600, 0, 400, 1000);
        frame.add(scroll);
    }
    
    // Skapar ytan och knappar för alla produkter
    private void createQuickButtonsArea(ArrayList<Product> productList) { // Hämtar in listan för alla produkter 
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEADING, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.setBackground(Color.green);
        panel.setPreferredSize(new Dimension(600, 600));

        for (Product product : productList){                    // For each loop som skapar alla knappar till frame
            JButton button = new JButton(product.getName());
            productButton.add(button);
            panel.add(button);
            
        }
        panel.setBounds(0, 0, 600, 600);
        frame.add(panel);
    }
        
        //Skapar ytor/labels och knapparna för "AddArea" dvs nedersta delan
        private void createAddArea() {
            
        inputProductName = new JLabel();
        inputProductName.setBounds(20, 650, 150, 30);
        inputProductName.setFont(new Font("Arial Black", Font.BOLD, 18));
        inputProductName.setOpaque(true);
        
        label = new JLabel("Antal");
        label.setBounds(190, 625, 300, 30);
        label.setForeground(Color.WHITE);
        
        inputCount = new JTextArea();
        inputCount.setBounds(185, 650, 50, 30);
        inputCount.setFont(new Font("Arial Black", Font.BOLD, 18));
        inputCount.setOpaque(true);
        inputCount.setText("");
        
        totalPrice = new JLabel();
        totalPrice.setBounds(370, 605, 180, 30);
        totalPrice.setForeground(Color.BLACK);
        totalPrice.setBackground(Color.WHITE);
        totalPrice.setOpaque(true);
        totalPrice.setText("Total   :   ");
        totalPrice.setFont(new Font("Arial Black", Font.PLAIN, 14));
        
        addToReceiptButton = new JButton("Add");
        addToReceiptButton.setBounds(370, 640, 100, 50);
        addToReceiptButton.setBackground(Color.cyan);
        addToReceiptButton.setFont(new Font("Arial Black", Font.PLAIN, 14));
        
        payButton = new JButton("Pay");
        payButton.setBounds(480, 640, 70, 50);
        payButton.setFont(new Font("Arial Black", Font.PLAIN, 14));
        
        removeButton = new JButton("Remove");
        removeButton.setBounds(260, 640, 100, 50);
        removeButton.setFont(new Font("Arial Black", Font.PLAIN, 14));
        removeButton.setBackground(Color.orange);
        frame.add(removeButton);
        
    }
}
