package KassaSystem;

import java.util.ArrayList;

public class ProductDatabase {
    ArrayList<Product> allProducts = new ArrayList<>();
    // Skapar och lägger till produkter/objekt till listan för "allProducts"
    public void addProducts() {

        Product kaffe = new Product("Kaffe", 20, 0.12);
        Product daim = new Product("Daim", 10, 0.12);
        Product chips = new Product("Chips", 25, 0.12);
        Product yoghurt = new Product("Yoghurt", 20, 0.12);
        Product läsk = new Product("Läsk", 15, 0.12);
        Product nalle = new Product("Nalle", 125, 0.25);
        Product påse = new Product("Påse", 3, 0.25);
        
        allProducts.add(kaffe);
        allProducts.add(daim);
        allProducts.add(chips);
        allProducts.add(yoghurt);
        allProducts.add(läsk);
        allProducts.add(nalle);
        allProducts.add(påse);
    }

}
        
      
