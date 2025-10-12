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
    Frames frames;
    ProductDatabase productDatabase;
    Receipt receipt;
    Product lastClickProduct = null;
    int items = 0;
    String count = String.valueOf(items);
    double total = 0;
    double moms12 = 0;
    double moms25 = 0;
    double totalSum = 0.0;
    double moms;
    double totalMomsHigh = 0.0;
    double totalMomsLow = 0.0;
    int receiptNo = 0;
    boolean remove = false;

    public CashRegister() {
        productDatabase = new ProductDatabase();
        productDatabase.addProducts();
        frames = new Frames(productDatabase.allProducts);
        receipt = new Receipt();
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

    private void addButtonClicked() {
        if (lastClickProduct == null || count.isEmpty()) {
            return;
        }
        total = lastClickProduct.getPrice() * items;
        totalSum = totalSum + total;
        receipt.addToReceiptRow(lastClickProduct.getName(), lastClickProduct.getPrice(), items,
                lastClickProduct.getMoms(), total);
        frames.receipt.append(receipt.receiptRow.get(receipt.receiptRow.size() - 1).toString());
        totalSumformat(totalSum);
        frames.inputProductName.setText("");
        countMoms();
        lastClickProduct = null;
        frames.addToReceiptButton.setText("Add");
        frames.addToReceiptButton.setBackground(Color.cyan);
        remove = false;
        frames.inputCount.setText(""); // xxxxxxx
    }

    private void payButtonClicked() {
        if (receipt.receiptRow.isEmpty()) {
            return;
        }
        frames.receipt.append("\n");
        frames.receipt.append("Moms%          Moms          Netto         Brutto\n");
        if (moms12 > 0) {
            frames.receipt.append(" 12%          " + String.format("%.2f     ", totalMomsLow)
                    + String.format("       %.2f", moms12 * 0.88) + String.format("        %.2f\n", moms12));
        }
        if (moms25 > 0) {
            frames.receipt.append(" 25%          " + String.format("%.2f     ", totalMomsHigh)
                    + String.format("       %.2f", moms25 * 0.75) + String.format("       %.2f\n\n", moms25));
        }
        frames.receipt.append("Total  Ink moms:                          " + totalSum + " SEK\n");
        frames.receipt.append("-----------------TACK FÖR DITT KÖP-----------------\n");
        startNewReceipt();
    };

    private void increaseCount(String produkt) {
        if (remove) {
            if (!frames.inputProductName.getText().equals(produkt)) {
                items = 0;
                items--;
                count = String.valueOf(items);
                frames.inputCount.setText(count);
            } else {
                items--;
                count = String.valueOf(items);
                frames.inputCount.setText(count);
            }
        } else {
            if (!frames.inputProductName.getText().equals(produkt)) {
                items = 0;
                items++;
                count = String.valueOf(items);
                frames.inputCount.setText(count);
            } else {
                items++;
                count = String.valueOf(items);
                frames.inputCount.setText(count);
            }
        }
    }

    private void totalSumformat(double totalSum) {
        String sTotalSum = Double.toString(totalSum);
        frames.totalPris.setText("Total   :       " + sTotalSum + "  SEK\n");
    }

    private void countMoms() {
        double productMoms = lastClickProduct.getMoms();
        double priceSum = lastClickProduct.getPrice() * items;
        double totalmoms = priceSum * productMoms;

        moms = totalmoms;

        if (productMoms == 0.25) {
            totalMomsHigh += totalmoms;
            moms25 += priceSum;
        } else {
            totalMomsLow += totalmoms;
            moms12 += priceSum;
        }
    }

    public void startNewReceipt() {
        lastClickProduct = null;
        receiptNo++;
        frames.inputCount.setText("");
        frames.inputProductName.setText("");
        frames.totalPris.setText("");
        totalSum = 0;
        totalMomsHigh = 0;
        totalMomsLow = 0;
        moms12 = 0;
        moms25 = 0;
        receipt.receiptRow.clear();

        JOptionPane.showMessageDialog(frames.frame, "Klicka för att starta nästa kvitto!");
        frames.receipt.setText("");
        frames.receipt.append("                     STEFANS SUPERSHOP\n");
        frames.receipt.append("----------------------------------------------------\n");
        frames.receipt.append("\n");
        frames.receipt.append("Kvittonummer: " + receiptNo + "        " + fDateAndTime + "\n"); // ++

        frames.receipt.append("Vara              Antal     Pris       Total\n");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
