package KassaSystem;

import java.util.ArrayList;

public class Receipt {
    ArrayList<ReceiptRow> receiptRow = new ArrayList<>();

    public void addToReceiptRow(String product, int price, int items, double moms, double total) {
        ReceiptRow row = new ReceiptRow(product, price, items, moms, total);
        receiptRow.add(row);
    }

    public class ReceiptRow {
        private String product;
        private int price;
        private int items;
        private double moms;
        private double total;

        public String getProduct() {
            return product;
        }
        public void setProduct(String product) {
            this.product = product;
        }

        public int getPrice() {
            return price;
        }
        public void setPrice(int price) {
            this.price = price;
        }

        public int getItems() {
            return items;
        }
        public void setItems(int items) {
            this.items = items;
        }

        public double getMoms() {
            return moms;
        }
        public void setMoms(double moms) {
            this.moms = moms;
        }

        public double getTotal() {
            return total;
        }
        public void setTotal(double total) {
            this.total = total;
        }

        ReceiptRow(String product, int price, int items, double moms, double total) {
            this.product = product;
            this.price = price;
            this.items = items;
            this.moms = moms;
            this.total = total;
        }

        @Override
        public String toString() {
            String spaceInText = "                     ";
            for (int j = 0; j < product.length(); j++) {
                spaceInText = spaceInText.substring(1);
            }
            String finalText = product + spaceInText + items + " *     " + price
                    + " =   " + total + " SEK\n"
                    + "Moms                 " + items + " *     " + String.format("%.0f", moms * 100)
                    + "% =  "
                    + String.format(" %.2f", (price * items * moms)) + " SEK\n\n";
            return finalText;
            

        }
    }

}
