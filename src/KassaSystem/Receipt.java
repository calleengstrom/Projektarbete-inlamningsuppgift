package KassaSystem;

import java.util.ArrayList;

public class Receipt {
    // Lista för att spara objekt/kvittorad
    ArrayList<ReceiptRow> receiptRowList = new ArrayList<>();

    public void newReceiptMessage(String newReceiptMessage){
        receiptRowList.add(new ReceiptRow(newReceiptMessage));
    }

    public void endReceiptText (String endReceiptText){
        receiptRowList.add(new ReceiptRow(endReceiptText));
    }

    // Tar in varibalrna och lägger till objektet(kvitto rad) receiptRow
    public void addToReceiptRow(String product, int price, int items, double moms, double total) {
        ReceiptRow row = new ReceiptRow(product, price, items, moms, total); // Skapar ett objekt för kvitto raden
        receiptRowList.add(row); // Lägger till objektet i listan receiptRow
    }

    // Intansvariablar för att skapa "objekt" / kvittorad
    public class ReceiptRow {
        private String product;
        private int price;
        private int items;
        private double moms;
        private double total;

        // Konstruktor för ReceiptRow
        ReceiptRow(String product, int price, int items, double moms, double total) {
            this.product = product;
            this.price = price;
            this.items = items;
            this.moms = moms;
            this.total = total;
        }
        // Konstruktor för kvittots start- och sluttext
        ReceiptRow(String startAndEndText){
            this.product = startAndEndText;
            
        }

        // Omvandlar objektet till en string, för att skriva ut den på kvitto-fönstret
        @Override
        public String toString() {
            if(price == 0){
                return product;
            }

            String spaceInText = "                     ";  // Skapar mellanrum mellan produkt och antal för att få en snyggare utskrift
            for (int j = 0; j < product.length(); j++) {
                spaceInText = spaceInText.substring(1); // Tarbort mellanrum beroende på hur långt produktens namn är. Så avstånd alltid är lika 
            }                                                      
            // Sammanställer texten med alla variablar och retunerar den till kvitto-fönstret
            String finalText = product + spaceInText + items + " *     " + price
                    + "         " + total + " SEK\n"
                    + "Moms                 " + items + " *     " + String.format("%.0f", moms * 100)
                    + "%     "
                    + String.format("   %.2f", (price * items * moms)) + " SEK\n\n";
            return finalText;

        }
    }
}

