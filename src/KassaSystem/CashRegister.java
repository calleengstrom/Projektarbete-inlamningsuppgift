package KassaSystem;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CashRegister implements ActionListener {
    LocalDateTime dateAndTime = LocalDateTime.now();
    DateTimeFormatter reFormatDateAndTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String fDateAndTime = dateAndTime.format(reFormatDateAndTime);
    int items = 0;
    String count = String.valueOf(items);
    Frames frames;
    ProductDatabase productDatabase;

    Product lastClickProduct = null; // Denna kommer alltid att innehålla senaste klickade produkten
    double totalSumma = 0.0;
    double totalMomsHigh = 0.0;
    double totalMomsLow = 0.0;
    int receiptNo = 0;
    boolean remove = false;

    public CashRegister() {
        productDatabase = new ProductDatabase();
        productDatabase.addProducts();
        frames = new Frames(productDatabase.allProducts);
        ArrayList<Product> productList = productDatabase.allProducts;

        for (int i = 0; i < frames.productButton.size(); i++) {
            frames.productButton.get(i);
            Product currentProduct = productList.get(i);
            frames.productButton.get(i).addActionListener(
                    event -> {
                        productClicked(currentProduct);
                    });

        }
        frames.removeButton.addActionListener(event -> {
            removeClicked(event);
        });

        frames.addToReceiptButton.addActionListener(event -> {
            addButtonClicked();
        });
        frames.payButton.addActionListener(event -> {
            payButtonClicked();
        });
    }

    private void productClicked(Product product) {
        lastClickProduct = product;
        increaseCount(product.getName());
        frames.inputProductName.setText(product.getName());
    }

    private void removeClicked(ActionEvent event) {
        if (!remove) {
            if (event.getSource() == frames.removeButton) {
                frames.addToReceiptButton.setText("Remove");
                frames.addToReceiptButton.setBackground(Color.RED);
                remove = true;
            }
        } else
            return;
    }

    private void increaseCount(String produkt) {
        if (remove) {
            if (!frames.inputProductName.getText().equals(produkt)) {
                items = 0;
                items--;
                String count = String.valueOf(items); // xxxxxxx
                frames.inputCount.setText(count);
            } else {
                items--;
                String count = String.valueOf(items); // xxxxxxx
                frames.inputCount.setText(count);
            }
        } else {
            if (!frames.inputProductName.getText().equals(produkt)) {
                items = 0;
                items++;
                String count = String.valueOf(items); // xxxxxxx
                frames.inputCount.setText(count);
            } else {
                items++;
                String count = String.valueOf(items); // xxxxxxx
                frames.inputCount.setText(count);
            }
        }

    }

    public void startNewReceipt() {
        lastClickProduct = null;
        receiptNo++;
        frames.inputCount.setText("");
        frames.inputProductName.setText("");
        frames.totalPris.setText("");
        totalSumma = 0;
        totalMomsHigh = 0;
        totalMomsLow = 0;

        JOptionPane.showMessageDialog(frames.frame, "Klicka för att starta nästa kvitto!");
        frames.receipt.setText("");
        frames.receipt.append("                     STEFANS SUPERSHOP\n");
        frames.receipt.append("----------------------------------------------------\n");
        frames.receipt.append("\n");
        frames.receipt.append("Kvittonummer: " + receiptNo + "        " + fDateAndTime + "\n"); // ++

        frames.receipt.append("Total                                        ------\n");
    }

    private void addButtonClicked() {
        if (lastClickProduct == null) {
            return;
        }
        count = String.valueOf(items);
        Double total = (double) lastClickProduct.getPrice() * Double.parseDouble(count);
        totalSumma = totalSumma + total;
        if (lastClickProduct.getMoms() == 0.25) {
            Double moms = (double) lastClickProduct.getPrice() * Double.parseDouble(count) * lastClickProduct.getMoms();
            totalMomsHigh = totalMomsHigh + moms;
        } else {
            Double moms = (double) lastClickProduct.getPrice() * Double.parseDouble(count) * lastClickProduct.getMoms();
            totalMomsLow = totalMomsLow + moms;
        }
        if (count.isEmpty()) {
            return;
        }
        frames.receipt.append(receiptTextFormat(lastClickProduct.getMoms(), total));
        frames.addToReceiptButton.setText("Add");
        frames.addToReceiptButton.setBackground(Color.cyan);
        remove = false;
        count = String.valueOf(0);
        frames.inputCount.setText(count); // xxxxxxx
    }

    private String receiptTextFormat(double moms, double total) {
        String spaceInText = "                     ";
        for (int j = 0; j < lastClickProduct.getName().length(); j++) {
            spaceInText = spaceInText.substring(1);
        }
        String finalText = lastClickProduct.getName() + spaceInText + count + " *     " + lastClickProduct.getPrice()
                + " =   " + total + " SEK\n"
                + "Moms                 " + count + " *     " + String.format("%.0f", lastClickProduct.getMoms() * 100)
                + "% =  "
                + String.format(" %.2f", (lastClickProduct.getPrice() * items * moms)) + " SEK\n\n";
        totalSummaformat(totalSumma);
        frames.inputProductName.setText("");
        lastClickProduct = null;
        return finalText;

    }

    private void totalSummaformat(double totalSumma) {
        String sTotalSumma = Double.toString(totalSumma);
        frames.totalPris.setText("Total   :       " + sTotalSumma + "  SEK\n");
    }

    private void payButtonClicked() {
        frames.receipt.append("\n");
        frames.receipt.append("Total                                " + totalSumma + " SEK\n");
        frames.receipt.append("Total Moms   12%:                    " + String.format("%.2f  SEK\n", totalMomsLow));
        frames.receipt.append("Total Moms   25%:                    " + String.format("%.2f  SEK\n", totalMomsHigh));
        frames.receipt.append("---------------TACK FÖR DITT KÖP---------------\n");
        startNewReceipt();
    };

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
