package KassaSystem;

    // Instansvariablar som ProductDatabase använder för att skapa produkerna, med getters och setters
public class Product {

    private String name;
    private int price;
    private double moms;

    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    
    public double getMoms() {
        return moms;
    }
    public void setMoms(double moms) {
        this.moms = moms;
    }
    
    // Konstruktor för att skapa produkter
    Product (String name, int price, double moms){
        this.name = name;
        this.price = price;
        this.moms = moms;
    }
    
    

}