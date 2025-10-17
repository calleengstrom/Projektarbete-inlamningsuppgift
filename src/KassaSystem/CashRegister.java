package KassaSystem;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.awt.event.*;


public class CashRegister implements ActionListener {

    Product lastClickProduct = null;
    // Hämtar/refererar till dem andra klass-filerna 
    Frames frames;
    ProductDatabase productDatabase;
    Receipt receipt;
    Methods methods;
    // Decklarerar variablar
    boolean remove = false;

    // "Huvud metod och konstrutor"
    public CashRegister() {
        // Initierar dem andra klasserna
        productDatabase = new ProductDatabase();
        productDatabase.addProducts(); //Lägg till produkter i produkt listan från konstruktorn i ProductDatabase / Product
        frames = new Frames(productDatabase.allProducts);  // Skickar listan till frames 
        receipt = new Receipt();
        methods = new Methods(this); // Skickar / kopplar ihop Cashregister och methods så methods "tar emot" lastClickProduct och listners
        methods.startNewReceipt();

        ArrayList<Product> productList = productDatabase.allProducts; // Hämtar in listan "lokalt" i denna klass

        // Skapar listners för knapparna från Frames
        for (int i = 0; i < frames.productButton.size(); i++) { // For-loop för att skapa listners för varje "produkt knapp"
            frames.productButton.get(i);                        // Hämtar varje produkt "index ifrån listan"
            Product currentProduct = productList.get(i);        // Deklarerar varje produkt från listan utfrån dens index, från productList.
            frames.productButton.get(i).addActionListener(      // Ger vatje knapp/produkt en listner
                event -> {
                    productClicked(currentProduct);             // När man klickar på knappen skickar den valda produkten till metoden som hanterar logiken.
                });                                             // Gäller också knapparna under 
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
    // Metod/logik för när man trycker på en produkt
    private void productClicked(Product product) { 
        lastClickProduct = product;
        if (!product.getName().equalsIgnoreCase("Töm")) {
            methods.increaseCount(product.getName(),remove);                       // Skickar vaidare produktens namn till metdon increaseCount
            frames.inputProductName.setText(product.getName());     // Uppdaterar framens "Valda produkt" till vald produkt
        }
        else{
            lastClickProduct = null;
            frames.inputCount.setText("");
            frames.inputProductName.setText("");
        }
    }

    // Metod när man trycker på Remove, för att kunna ta bort / göra retur på produkter.
    private void removeClicked(ActionEvent event) {
        if (!remove) {                                        // Om remove är false
            frames.addToReceiptButton.setText("Remove"); // Ändrar kanppen add till remove och byterr färg till röd
            frames.addToReceiptButton.setBackground(Color.RED); 
            frames.removeButton.setText("Return");       // Ändrar texten på remove knappen till Return, om man vill åter gå till add
            remove = true;                                    
        } else{
            frames.addToReceiptButton.setText("Add");    // Om man trycker på remove igen (nu return), återställs knapparna Remove/Add 
            frames.addToReceiptButton.setBackground(Color.cyan);
            frames.removeButton.setText("Remove");
            remove = false;
        }
            
    }
    // Metod när man trycker på add.
    private void addButtonClicked() {
        if (lastClickProduct == null || methods.count.isEmpty()) { // Kollar så det finns en vald product
            return;
        }
        else{
            try {
               Integer.parseInt(frames.inputCount.getText()); // Kollar så det är siffror i antal
            }
            catch(NumberFormatException error){ // Är det inte det kommer ett popup fönster som ber användaren mata in antal
                JOptionPane.showMessageDialog(frames.frame, "Du behöver ange siffra i anatl!");
                frames.inputCount.setText("");
                return;
            }

            methods.items = Integer.parseInt(frames.inputCount.getText()); //Om man manuellt skirvit in antal hämtar den antal
            methods.total = lastClickProduct.getPrice() * methods.items; // Räknar ut kostnaden för vald produkt * antalet
            methods.totalSum = methods.totalSum + methods.total;                 // Räknar ut summan av ALLA produkter på hela kvittot
            // Skickar variablarna till Receiptrow konstruktron, Namn, Pris, antal/count, moms och total
            receipt.addToReceiptRow(lastClickProduct.getName(), lastClickProduct.getPrice(), methods.items, 
            lastClickProduct.getMoms(), methods.total);
            
            // Hämtar det sista ("index") objektet (Produkten) från receiptRow
            // "receipt.receiptRow.get(receipt.receiptRow.size()" - Hämtar hela listans längd (Tex om det bara finns 1 objekt hämtar den 1)
            // eftersom java räknar listans första objektet som 0, när vi sen vill hämta det
            // så behöver man plocka bort "- 1)" från size för att få det sista objektet
            frames.receipt.append(receipt.receiptRowList.get(receipt.receiptRowList.size() - 1).toString()); 
            
            methods.totalSumformat(methods.totalSum); // Skickar / uppdaterar Totalsumman 
            methods.countMoms();              // Kallar på metod för att räkna ut moms
            frames.inputProductName.setText("");
            lastClickProduct = null;
            frames.removeButton.setText("Remove");          // Återställer knapparna Remove / Add efter man lagt till produkt till kvittot.
            frames.addToReceiptButton.setText("Add");
            frames.addToReceiptButton.setBackground(Color.cyan);
            remove = false;
            frames.inputCount.setText(""); 
        }
    }
    
    private void payButtonClicked() {
        if (methods.totalSum == 0) { // Om det inte finns något i Receiptrow, return;
            return;
        }
        methods.endReceipt();
        methods.startNewReceipt(); // Nytt kvitto startas
    };
    
    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}

 