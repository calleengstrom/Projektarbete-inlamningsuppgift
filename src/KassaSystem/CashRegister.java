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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.event.*;
import java.time.LocalDateTime; // ++
import java.time.format.DateTimeFormatter;

public class CashRegister implements ActionListener {
    LocalDateTime dateAndTime = LocalDateTime.now(); // ++
    DateTimeFormatter reFormatDateAndTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); // ++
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

    public CashRegister(){
        productDatabase = new ProductDatabase();
        productDatabase.addProducts();
        frames = new Frames(productDatabase.allProducts);
        ArrayList<Product> productList = productDatabase.allProducts;

        for(int i = 0; i < frames.productButton.size() ;i ++){
            frames.productButton.get(i);
            Product currenProduct = productList.get(i);
            frames.productButton.get(i).addActionListener(
                event ->{
                productClicked(currenProduct);
            });
            
        }
    }

    
    
    public void productClicked(Product product){
        lastClickProduct = product;
        increaseCount(product.getName());
        frames.inputProductName.setText(product.getName());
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



    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
    // public void startNewReceipt() {
    //     lastClickProduct = null;
    //     receiptNo++;
    //     inputCount.setText("");
    //     inputProductName.setText("");
    //     totalPris.setText("");
    //     totalSumma = 0;
    //     totalMomsHigh = 0;
    //     totalMomsLow =0;
    //     // förslag på lösning till att rensar fönstret, ni får komma på andra sätt
    //     // också!
    //     // alternativ 1 - TIMER
    //     // alternativ 2 - Message Box
    //     // https://docs.oracle.com/javase/tutorial/uiswing/components/dialog.html
    //     JOptionPane.showMessageDialog(frame, "Klicka för att starta nästa kvitto!");
    //     // alternativ 3 - SLEEP 3 sekunder
    //     // alternativ 4 - lägg till en knapp
    //     receipt.setText("");
    //     receipt.append("                     STEFANS SUPERSHOP\n");
    //     receipt.append("----------------------------------------------------\n");
    //     receipt.append("\n");
    //     receipt.append("Kvittonummer: " + receiptNo + "        " + fDateAndTime + "\n"); // ++
    //     // receipt.append("----------------------------------------------------\n");
    //     // receipt.append("Kaffe Gevalia 5 * 51.00 = 255.00 \n");
    //     // receipt.append("Nallebjörn 1 * 110.00 = 110.00 \n");
    //     receipt.append("Total                                        ------\n");
    //     // receipt.append(" 306.00\n");
    //     // receipt.append("TACK FÖR DITT KÖP\n");
    // }
    
    
    // addToReceiptButton.addActionListener(event -> {
        //     // om man kilckar på "Add" button
        //     // om man inte har valt någon produkt, då händer det ingenting
        //     if (lastClickProduct == null) {
            //         return;
            //     }
            //     count = String.valueOf(items);
            //     Double total = (double) lastClickProduct.getPrice() * Double.parseDouble(count);
            //     totalSumma = totalSumma + total;
            //     if (lastClickProduct.getMoms() == 0.25) {
                //         Double moms = (double) lastClickProduct.getPrice() * Double.parseDouble(count) * lastClickProduct.getMoms();
                //         totalMomsHigh = totalMomsHigh + moms;
                //     }
        //     else{
        //         Double moms = (double) lastClickProduct.getPrice() * Double.parseDouble(count) * lastClickProduct.getMoms();
        //         totalMomsLow = totalMomsLow + moms;
        //     }
        //     if (count.isEmpty()) {
        //         return;
        //     }
        //     receipt.append(receiptTextFormat(lastClickProduct.getMoms(), total));
        //     addToReceiptButton.setText("Add");
        //     addToReceiptButton.setBackground(Color.cyan);
        //     remove = false;
        //     count = String.valueOf(0);
        //     inputCount.setText(count); // xxxxxxx
        // });
        // payButton.addActionListener(event -> {
        //     receipt.append("\n");
        //     receipt.append("Total                                " + totalSumma + " SEK\n");
        //     receipt.append("Total Moms   12%:                    " + String.format("%.2f  SEK\n",totalMomsLow) );
        //     receipt.append("Total Moms   25%:                    " + String.format("%.2f  SEK\n",totalMomsHigh) );
        //     receipt.append("---------------TACK FÖR DITT KÖP---------------\n");
        //     startNewReceipt();
        // });

        // removeButton.addActionListener(event -> {
        //     if (!remove) {
        //         if (event.getSource() == removeButton) {
        //             // removeButton.setBackground(Color.RED);
        //             addToReceiptButton.setText("Remove");
        //             addToReceiptButton.setBackground(Color.RED);
        //             remove = true;
        //         }
        //     } else
        //         return;
        // });

 

    // }


    // private String receiptTextFormat(double moms, double total) {
    //     String spaceInText = "                     ";
    //     for (int j = 0; j < lastClickProduct.getName().length(); j++) {
    //         spaceInText = spaceInText.substring(1);
    //     }
    //     String finalText = lastClickProduct.getName() + spaceInText + count + " *     " + lastClickProduct.getPrice()
    //             + " =   " + total + " SEK\n"
    //             + "Moms                 " + count + " *     " + String.format("%.0f",lastClickProduct.getMoms()*100)+"% =  "
    //             + String.format(" %.2f", (lastClickProduct.getPrice() * items * moms)) + " SEK\n\n";
    //     totalSummaformat(totalSumma);
    //     inputProductName.setText("");
    //     lastClickProduct = null;
    //     return finalText;

    // }

    // private void totalSummaformat(double totalSumma) {
    //     String sTotalSumma = Double.toString(totalSumma);
    //     frames.totalPris.setText("Total   :       " + sTotalSumma + "  SEK\n");
    // }


