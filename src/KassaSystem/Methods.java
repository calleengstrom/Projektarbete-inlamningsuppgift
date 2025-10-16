package KassaSystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class Methods {
    // Hämtar dem andra klasserna
    CashRegister cashRegister;
    Frames frames;
    Receipt receipt;
    // Decklarerar variablar
    int items = 0;
    String count;
    double total = 0;
    double netto12 = 0;
    double brutto12 = 0;
    double netto25 = 0;
    double brutto25 = 0;
    double totalSum = 0;
    double moms = 0;
    double totalMomsHigh = 0;
    double totalMomsLow = 0;
    int receiptNo = 1;
    boolean remove = false;

    protected Methods(CashRegister cashRegister) {
        this.cashRegister = cashRegister;
        this.frames = cashRegister.frames;
        this.receipt = cashRegister.receipt;
    }

    protected void increaseCount(String product) { // Tar emot tryckt produkt
        if (!product.equalsIgnoreCase("Töm")) {
            boolean checkProduct = frames.inputProductName.getText().equals(product); // Kollar om man trycker på samma produkt
            
            if (!checkProduct) { // Om man trycker på en annan produkt återställs counter
                items = 0;
            }
            if (remove) { // Om remove är true (tryckt på remove) räknar den neråt för varje tryck
                items--;
            } else { // Annars räknar uppåt för varje tryck
                items++;
            }
            count = String.valueOf(items); // Konverterar "items (int) hur många gånger man tryckt" till en String
            frames.inputCount.setText(count); // Uppdaterar countern i frames till hur många gånger man tryck (Antalet av
            // produkten)
        }
        else{
            items = 0;
            frames.inputProductName.setText("");
            frames.inputCount.setText("");
        }
    }

    protected void totalSumformat(double totalSum) {
        String sTotalSum = Double.toString(totalSum);
        frames.totalPris.setText("Total   :       " + sTotalSum + "  SEK\n");
    }

    // Metod för att räkna ut moms
    protected void countMoms() {
        double productMoms = cashRegister.lastClickProduct.getMoms(); // Hämtar senaste tryckta produktens moms och
                                                                      // deklaraear den till ny intern variabel
        double priceSum = cashRegister.lastClickProduct.getPrice() * items; // Hämtar pris/totalen för senaste
                                                                            // produktens, pris * antal
        moms = priceSum * productMoms; // Sparar och räknar ut moms-kostanden för vald produkt

        if (productMoms == 0.25) { // Om produktens moms är 25%
            totalMomsHigh += moms; // Sparar den totala summan av momsen för produkter med 25%
            brutto25 += priceSum; // Sparar den totla brutto kostnaden för alla produkter med 25% moms ()
            netto25 = brutto25 * 0.75; // Sparar netto kostnaden för alla produkter med 25% moms ()
        } else {
            totalMomsLow += moms; // Samma logik fast för produkter med 12% moms
            brutto12 += priceSum;
            netto12 = brutto12 * 0.88;
        }
    }

    // Hämtar lokal tid och gör om det till en String
    protected String getTime() {
        LocalDateTime dateAndTime = LocalDateTime.now();
        DateTimeFormatter reFormatDateAndTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fDateAndTime = dateAndTime.format(reFormatDateAndTime);
        return fDateAndTime;
    }

    protected void startNewReceipt() {
        cashRegister.lastClickProduct = null;
        receiptNo++;
        // Nollställer alla variablar
        frames.inputCount.setText("");
        frames.inputProductName.setText("");
        frames.totalPris.setText("");
        totalSum = 0;
        totalMomsHigh = 0;
        totalMomsLow = 0;
        netto12 = 0;
        brutto12 = 0;
        netto25 = 0;
        brutto25 = 0;
        for (int i = 0; i < receipt.receiptRowList.size(); i ++){
        System.out.println(receipt.receiptRowList.get(i));
        }
        receipt.receiptRowList.clear(); // Tömmer receiptRow för att spara data minne. I ett verkligt scenario hade man -
                                        // skickat det till en databas först, för att lagra alla kvitton.

        JOptionPane.showMessageDialog(frames.frame, "Klicka för att starta nästa kvitto!");
        frames.receipt.setText("");
        String newReceiptMessage = "                   STEFANS SUPERSHOP\n"
                + "----------------------------------------------------\n"
                + "\n"
                + "Vara              Antal     Pris       Total\n";
        receipt.newReceiptMessage(newReceiptMessage);
        frames.receipt.append(newReceiptMessage);
    }

    protected void endReceipt() {
        String fDateAndTime = getTime();
        String endReceiptText = "\n"
                + "Moms%          Moms          Netto         Brutto \n"
                + " 12%          " + String.format("%.2f     ", totalMomsLow)
                + String.format("       %.2f", netto12)
                + String.format("        %.2f\n", brutto12)
                + " 25%          " + String.format("%.2f     ", totalMomsHigh)
                + String.format("       %.2f", netto25)
                + String.format("       %.2f\n\n", brutto25)
                + "Total  Ink moms:                          " + totalSum + " SEK\n\n"
                + "Kvittonummer: " + receiptNo + "        " + fDateAndTime + "\n"
                + "------------------TACK FÖR DITT KÖP------------------\n";
        receipt.endReceiptText(endReceiptText);
        frames.receipt.append(endReceiptText);

        // Lägger till slutrad på kvittot med totla kostnaden, total moms, brutto/netto
        // från båda moms-satserna
        // Flyttat
        // Kvitto nummer
        // och tid så
        // den läggs
        // till sist på
        // kvittot.
        // Mer logiskt och verklighets
        // troget att det skriv ut när
        // köpet är klart.
    }

    

}
