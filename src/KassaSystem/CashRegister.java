package KassaSystem;

import java.awt.Color;
import java.util.ArrayList;
import java.awt.event.*;

public class CashRegister implements ActionListener {

    Product lastClickProduct = null;
    // Hämtar/deklarerar in dem andra klass-filerna 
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
        methods = new Methods(this);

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
            methods.increaseCount(product.getName());                       // Skickar vaidare produktens namn till metdon increaseCount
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
        if (lastClickProduct == null || methods.count.isEmpty()) {
            return;
        }
        else{

            methods.total = lastClickProduct.getPrice() * methods.items; // Räknar ut kostnaden för vald produkt * antalet
            methods.totalSum = methods.totalSum + methods.total;                 // Räknar ut summan av ALLA produkter på hela kvittot
            // Skickar variablarna till Receipt konstruktron, Namn, Pris, antal/count, moms och total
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

    // String fDateAndTime = getTime();
    //     if (methods.totalSum == 0) { // Om det inte finns något i Receiptrow, return;
    //         return;
    //     }
    //     // Lägger till slutrad på kvittot med totla kostnaden, total moms, brutto/netto från båda moms-satserna
    //     frames.receipt.append("\n");
    //     frames.receipt.append("Moms%          Moms          Netto         Brutto\n");
    //     if (methods.netto12 > 0) {
    //         frames.receipt.append(" 12%          " + String.format("%.2f     ", methods.totalMomsLow)
    //                 + String.format("       %.2f", methods.netto12) + String.format("        %.2f\n", methods.brutto12));
    //     }
    //     if (methods.netto25 > 0) {
    //         frames.receipt.append(" 25%          " + String.format("%.2f     ", methods.totalMomsHigh)
    //                 + String.format("       %.2f", methods.netto25) + String.format("       %.2f\n\n", methods.brutto25));
    //     }
    //     frames.receipt.append("Total  Ink moms:                          " + methods.totalSum + " SEK\n\n");
    //     frames.receipt.append("Kvittonummer: " + methods.receiptNo + "        " + fDateAndTime + "\n"); // Flyttat Kvitto nummer och tid så den läggs till sist på kvittot. 
    //     frames.receipt.append("------------------TACK FÖR DITT KÖP------------------\n");   // Mer logiskt och verklighets troget att det skriv ut när köpet är klart.
    //     methods.startNewReceipt(); // Nytt kvitto startas
    // };



    // Metod för att öka antalet / count för varje gång man trycker på en produkt
    // private void increaseCount(String product) { // Tar emot tryckt produkt
    //     boolean checkProduct = frames.inputProductName.getText().equals(product); // Kollar om man trycker på samma produkt
    //     if (!checkProduct) {     // Om man trycker på en annan produkt återställs counter
    //         items = 0;
    //     }
    //     if (remove) { // Om remove är true (tryckt på remove) räknar den neråt för varje tryck
    //         items--;
    //     }
    //     else{         // Annars räknar uppåt för varje tryck
    //         items++;
    //     }
    //     count = String.valueOf(items);  // Konverterar "items (int) hur många gånger man tryckt"  till en String
    //     frames.inputCount.setText(count);   // Uppdaterar countern i frames till hur många gånger man tryck (Antalet av produkten)
    // }
    
    // Metod för ändra totalsuman till en string, och uppdaterar frames till nya totalsumman
    // private void totalSumformat(double totalSum) {
    //     String sTotalSum = Double.toString(totalSum);
    //     frames.totalPris.setText("Total   :       " + sTotalSum + "  SEK\n");
    // }
    
    // // Metod för att räkna ut moms
    // private void countMoms() {
    //     double productMoms = lastClickProduct.getMoms(); // Hämtar senaste tryckta produktens moms och deklaraear den till ny intern variabel
    //     double priceSum = lastClickProduct.getPrice() * items; // Hämtar pris/totalen för senaste produktens, pris * antal
    //     moms = priceSum * productMoms;  // Sparar och räknar ut moms-kostanden för vald produkt
    //     if (productMoms == 0.25) { // Om produktens moms är 25% 
    //         totalMomsHigh += moms; // Sparar den totala summan av momsen för produkter med 25%
    //         brutto25 += priceSum;    // Sparar den totla brutto kostnaden för alla produkter med 25% moms ()
    //         netto25 = brutto25*0.75;    // Sparar netto kostnaden för alla produkter med 25% moms ()
    //     } else {
    //         totalMomsLow += moms;       //Samma logik fast för produkter med 12% moms
    //         brutto12 += priceSum;
    //         netto12 = brutto12*0.88;
    //     }
    // }
    // Metod när man tryckt på Pay
    

    //Hämtar lokal tid och gör om det till en String 
    // public void startNewReceipt() {
    //     lastClickProduct = null;
    //     receiptNo++;
    //     // Nollställer alla variablar
    //     frames.inputCount.setText("");
    //     frames.inputProductName.setText("");
    //     frames.totalPris.setText("");
    //     totalSum = 0;
    //     totalMomsHigh = 0;
    //     totalMomsLow = 0;
    //     netto12 = 0;
    //     brutto12 =0;
    //     netto25 = 0;
    //     brutto25 =0;
    //     receipt.receiptRowList.clear(); // Tömmer receiptRow för att spara data minne. I ett verkligt scenario hade man skickat det till en databas först, för att lagra alla kvitton.
        
    //     JOptionPane.showMessageDialog(frames.frame, "Klicka för att starta nästa kvitto!");
    //     frames.receipt.setText("");
    //     String newReceiptMessage = "                   STEFANS SUPERSHOP\n"
    //             + "----------------------------------------------------\n"
    //             + "\n"
    //             + "Vara              Antal     Pris       Total\n";
    //     receipt.newReceiptMessage(newReceiptMessage);
    //     frames.receipt.append(newReceiptMessage);
    // }

