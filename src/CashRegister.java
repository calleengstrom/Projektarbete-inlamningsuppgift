package Testkassa;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.TextArea;
import java.awt.Desktop.Action;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.event.*;
import java.time.LocalDateTime; // ++
import java.time.format.DateTimeFormatter;

public class CashRegister implements ActionListener {
    LocalDateTime dateAndTime = LocalDateTime.now(); // ++
    DateTimeFormatter reFormatDateAndTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // ++
    String fDateAndTime = dateAndTime.format(reFormatDateAndTime);
    int items = 0;
    String count = String.valueOf(items);
    ArrayList<Product> allProducts = new ArrayList<>();

    JFrame frame;
    JTextArea receipt;
    JTextArea inputProductName;
    JButton kaffeButton;
    JButton nalleButton;
    JButton läskButton;
    JButton chipsButton;
    JButton yoghurtButton;
    JButton daimButton;
    JButton removeButton;
    JButton addToReceiptButton;
    JButton payButton;
    JLabel inputCount;
    JLabel label;
    JLabel totalPris;

    // exempel på kaffe och daim
    Product kaffe;
    Product daim;
    Product chips;
    Product nalle;
    Product läsk;
    Product yoghurt;
    Product lastClickProduct = null; // Denna kommer alltid att innehålla senaste klickade produkten
    double totalSumma = 0.0;
    int receiptNo = 0;
    boolean remove = false;

    public CashRegister() {
        frame = new JFrame("IOT25 POS");

        createReceiptArea();
        createQuickButtonsArea();
        createAddArea();
        addProducts();
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.add(inputProductName);
        frame.add(label);
        frame.add(inputCount);
        frame.add(totalPris);
        frame.add(addToReceiptButton);
        frame.add(payButton);
    }

    public void startNewReceipt() {
        lastClickProduct = null;
        receiptNo++;
        inputCount.setText("");
        inputProductName.setText("");
        // förslag på lösning till att rensar fönstret, ni får komma på andra sätt
        // också!
        // alternativ 1 - TIMER
        // alternativ 2 - Message Box
        // https://docs.oracle.com/javase/tutorial/uiswing/components/dialog.html
        JOptionPane.showMessageDialog(frame, "Klicka för att starta nästa kvitto!");
        // alternativ 3 - SLEEP 3 sekunder
        // alternativ 4 - lägg till en knapp

        receipt.setText("");

        receipt.append("                     STEFANS SUPERSHOP\n");
        receipt.append("----------------------------------------------------\n");
        receipt.append("\n");
        receipt.append("Kvittonummer: " + receiptNo + "        " + fDateAndTime + "\n"); // ++
        // receipt.append("----------------------------------------------------\n");
        // receipt.append("Kaffe Gevalia 5 * 51.00 = 255.00 \n");
        // receipt.append("Nallebjörn 1 * 110.00 = 110.00 \n");
        receipt.append("Total                                        ------\n");
        // receipt.append(" 306.00\n");
        // receipt.append("TACK FÖR DITT KÖP\n");

    }

    // int receiptTotal = 0;
    private void addProducts() {
        kaffe = new Product();
        kaffe.setName("Kaffe");
        kaffe.setPrice(20);
        allProducts.add(kaffe);

        daim = new Product();
        daim.setName(("Daim"));
        daim.setPrice(10);
        allProducts.add(daim);

        chips = new Product(); // ++
        chips.setName(("Chips"));
        chips.setPrice(25);
        allProducts.add(chips); // ++

        nalle = new Product(); // ++
        nalle.setName(("Nalle"));
        nalle.setPrice(125);
        allProducts.add(nalle); // ++

        läsk = new Product(); // ++
        läsk.setName(("Läsk"));
        läsk.setPrice(15);
        allProducts.add(läsk); // ++

        yoghurt = new Product(); // ++
        yoghurt.setName(("Yoghurt"));
        yoghurt.setPrice(20);
        allProducts.add(yoghurt); // ++

    }

    private void createAddArea() {

        inputProductName = new JTextArea();
        inputProductName.setBounds(20, 650, 150, 30);
        inputProductName.setFont(new Font("Arial Black", Font.BOLD, 18));

        label = new JLabel("Antal");
        label.setBounds(190, 625, 300, 30);
        label.setForeground(Color.WHITE);

        inputCount = new JLabel();
        inputCount.setBounds(185, 650, 50, 30);
        inputCount.setFont(new Font("Arial Black", Font.BOLD, 18));
        inputCount.setOpaque(true);
        inputCount.setText("");

        totalPris = new JLabel();
        totalPris.setBounds(370, 605, 180, 30);
        totalPris.setForeground(Color.BLACK);
        totalPris.setBackground(Color.WHITE);
        totalPris.setOpaque(true);
        totalPris.setText("Total   :   ");
        totalPris.setFont(new Font("Arial Black", Font.PLAIN, 14));

        addToReceiptButton = new JButton("Add");
        addToReceiptButton.setBounds(370, 640, 100, 50);
        addToReceiptButton.setBackground(Color.cyan);
        addToReceiptButton.setFont(new Font("Arial Black", Font.PLAIN, 14));

        addToReceiptButton.addActionListener(event -> {
            // om man kilckar på "Add" button
            // om man inte har valt någon produkt, då händer det ingenting
            if (lastClickProduct == null) {
                return;
            }

            count = String.valueOf(items);
            Double total = (double) lastClickProduct.getPrice() * Double.parseDouble(count);
            totalSumma = totalSumma + total;

            if (count.isEmpty()) {
                return;
            }
            receipt.append(receiptTextFormat(lastClickProduct.getName(), total));
            // annars visar man nedanstående text
            // receipt.append("Nu klickade man på add\n");
            // if (lastClickProduct.getName().length() == 5) {
            //     receipt.append(lastClickProduct.getName()
            //             + "                " + count + " *     "
            //             + lastClickProduct.getPrice()
            //             + " =   " + total + " SEK\n"
            //             + "Moms                " + count + "      "
            //             + "12%    " + (lastClickProduct.getPrice() * items) * 0.12 + "SEK");
            //     String sTotalSumma = Double.toString(totalSumma);
            //     totalPris.setText("Total   :          " + sTotalSumma + "  SEK\n");
            //     inputProductName.setText("");
            //     lastClickProduct = null;
            // } else if (lastClickProduct.getName().length() == 7) {
            //     receipt.append(lastClickProduct.getName()
            //             + "              " + count + " *     "
            //             + lastClickProduct.getPrice()
            //             + " =   " + total + " SEK\n");
            //     String sTotalSumma = Double.toString(totalSumma);
            //     totalPris.setText("Total   :   " + sTotalSumma + "  SEK");
            //     inputProductName.setText("");
            //     lastClickProduct = null;
            // } else if (lastClickProduct.getName().length() == 4) {
            //     receipt.append(lastClickProduct.getName()
            //             + "                 " + count + " *     "
            //             + lastClickProduct.getPrice()
            //             + " =   " + total + " SEK\n");
            //     String sTotalSumma = Double.toString(totalSumma);
            //     totalPris.setText("Total   :   " + sTotalSumma + "  SEK");
            //     inputProductName.setText("");

            //     lastClickProduct = null;
            // }
            // removeButton.setText("Remove");
            // removeButton.setBackground(Color.LIGHT_GRAY);
            addToReceiptButton.setText("Add");
            addToReceiptButton.setBackground(Color.cyan);
            remove = false;
            count = String.valueOf(0);
            inputCount.setText(count); // xxxxxxx
        });

        payButton = new JButton("Pay");
        payButton.setBounds(480, 640, 70, 50);
        payButton.setFont(new Font("Arial Black", Font.PLAIN, 14));
        payButton.addActionListener(event -> {
            receipt.append("\n");
            receipt.append("Total                                " + totalSumma + " SEK\n");
            receipt.append("---------------TACK FÖR DITT KÖP---------------\n");
            totalSumma = 0;
            String sTotalSumma = Double.toString(totalSumma);
            totalPris.setText("Total   :   " + sTotalSumma + "  SEK");
            startNewReceipt();
        });

    }

    private void createQuickButtonsArea() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEADING, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.setBackground(Color.green);
        panel.setPreferredSize(new Dimension(600, 600));

        removeButton = new JButton("Remove");
        removeButton.setBounds(260, 640, 100, 50);
        removeButton.setFont(new Font("Arial Black", Font.PLAIN, 14));
        removeButton.setBackground(Color.orange);
        removeButton.addActionListener(event -> {
            if (!remove) {
                if (event.getSource() == removeButton) {
                    // removeButton.setBackground(Color.RED);
                    addToReceiptButton.setText("Remove");
                    addToReceiptButton.setBackground(Color.RED);
                    remove = true;

                }
            } else
                return;
        });
        frame.add(removeButton);

        kaffeButton = new JButton("Kaffe");
        panel.add(kaffeButton);
        kaffeButton.addActionListener(event -> {
            lastClickProduct = kaffe;
            increaseCount("Kaffe");
            inputProductName.setText(lastClickProduct.getName());

        });

        daimButton = new JButton("Daim");
        panel.add(daimButton);
        daimButton.addActionListener(event -> {
            lastClickProduct = daim;
            increaseCount("Daim");
            inputProductName.setText(lastClickProduct.getName());
        });

        nalleButton = new JButton("Nalle");
        panel.add(nalleButton);
        nalleButton.addActionListener(event -> {
            lastClickProduct = nalle;
            increaseCount("Nalle");
            inputProductName.setText(lastClickProduct.getName());
        });

        läskButton = new JButton("Läsk");
        panel.add(läskButton);
        läskButton.addActionListener(event -> {
            lastClickProduct = läsk;
            increaseCount("Läsk");
            inputProductName.setText(lastClickProduct.getName());
        });

        chipsButton = new JButton("Chips");
        panel.add(chipsButton);
        chipsButton.addActionListener(event -> { // ++
            lastClickProduct = chips;
            increaseCount("Chips");
            inputProductName.setText(lastClickProduct.getName()); // ++
        });

        yoghurtButton = new JButton("Yoghurt");
        panel.add(yoghurtButton);
        yoghurtButton.addActionListener(event -> { // ++
            lastClickProduct = yoghurt;
            increaseCount("Yoghurt");
            inputProductName.setText(lastClickProduct.getName()); // ++
        });

        panel.setBounds(0, 0, 600, 600);

        frame.add(panel);
    }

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
    // Kvitto är enbart en text area

    private void increaseCount(String produkt) {
        if (remove) {
            if (!inputProductName.getText().equals(produkt)) {
                items = 0;
                items--;
                String count = String.valueOf(items); // xxxxxxx
                inputCount.setText(count);
            } else {
                items--;
                String count = String.valueOf(items); // xxxxxxx
                inputCount.setText(count);
            }
        } else {
            if (!inputProductName.getText().equals(produkt)) {
                items = 0;
                items++;
                String count = String.valueOf(items); // xxxxxxx
                inputCount.setText(count);
            } else {
                items++;
                String count = String.valueOf(items); // xxxxxxx
                inputCount.setText(count);
            }
        }

    }

    

    public String receiptTextFormat(String produktName, double total){
        // total = total;
        // produktName = produktName;
        String spaceInText = "                     ";
            for(int j =0 ; j < lastClickProduct.getName().length(); j++){
                spaceInText = spaceInText.substring(1);   
            }
            String finalText = lastClickProduct.getName() + spaceInText +count+ " *     " + lastClickProduct.getPrice()
            + " =   " + total + " SEK\n" 
            + "Moms                 " + count + " *    " + "12%    " 
            + (lastClickProduct.getPrice() * items * 0.12) + " SEK\n";
            return finalText;
          
        }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }

}