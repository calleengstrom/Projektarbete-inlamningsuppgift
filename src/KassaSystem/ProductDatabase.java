package KassaSystem;

import java.util.ArrayList;

public class ProductDatabase {
    ArrayList<Product> allProducts = new ArrayList<>();
    
    public void addProducts() {

        Product kaffe = new Product("Kaffe", 20, 0.12);
        Product daim = new Product("Daim", 10, 0.12);
        Product chips = new Product("Daim", 25, 0.12);
        Product yoghurt = new Product("Yoghurt", 20, 0.12);
        Product läsk = new Product("Läsk", 15, 0.12);
        Product nalle = new Product("Nalle", 125, 0.25);
        
        allProducts.add(kaffe);
        allProducts.add(daim);
        allProducts.add(chips);
        allProducts.add(yoghurt);
        allProducts.add(läsk);
        allProducts.add(nalle);
    }
        public ArrayList<Product> getAllProducts(){
            return allProducts;
        }
        
        // kaffe = new Product();
        // kaffe.setName("Kaffe");
        // kaffe.setPrice(20);
        // kaffe.setMoms(0.12);
        // allProducts.add(kaffe);

        // daim = new Product();
        // daim.setName(("Daim"));
        // daim.setPrice(10);
        // daim.setMoms(0.12);
        // allProducts.add(daim);

        // chips = new Product(); // ++
        // chips.setName(("Chips"));
        // chips.setPrice(25);
        // chips.setMoms(0.12);
        // allProducts.add(chips); // ++

        // nalle = new Product(); // ++
        // nalle.setName(("Nalle"));
        // nalle.setMoms(0.25);
        // nalle.setPrice(125);

        // allProducts.add(nalle); // ++

        // läsk = new Product(); // ++
        // läsk.setName(("Läsk"));
        // läsk.setPrice(15);
        // läsk.setMoms(0.12);
        // allProducts.add(läsk); // ++

        // yoghurt = new Product(); // ++
        // yoghurt.setName(("Yoghurt"));
        // yoghurt.setPrice(20);
        // yoghurt.setMoms(0.12);
        // allProducts.add(yoghurt); // ++

}
