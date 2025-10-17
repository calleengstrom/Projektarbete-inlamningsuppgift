package KassaSystem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    ArrayList<Product> allProducts = new ArrayList<>();
    // Skapar och lägger till produkter/objekt till listan för "allProducts"
    public void addProducts() {

        try{ 
            List<String> eachProductFromFile = Files.readAllLines(Paths.get("Products.txt")); //Läserin alla "produkter"/rader från txt filen och sparar varje rad som EN String i en lista här
            for(String eachProduct : eachProductFromFile){            // For each loop, går igenom alla "produkter" rad för rad
                String[] eachVariable = eachProduct.split(";"); // Eftersom varje rad kommer in som en String tex (Kaffe;20;0.12) behöver vi splita upp den efter varje ";"
                                                                      // Då blir strängen istället en Array / List, där "Kaffe blir index 0" ,"20 index 1", "0.12 index 2"
                                                                      
                String name = eachVariable[0]; // Här tilldelar vi variablen (med samma exempel) name Kaffe från "index 0"
                int price = Integer.parseInt(eachVariable[1]); // Samma här, men här behöver vi också konvertera om 20 till en Int
                double moms = Double.parseDouble(eachVariable[2]); // även här, men konverta om det till double

                Product product = new Product(name, price, moms); // Här skickar vi sedan in variablerna till konstruktorn
                allProducts.add(product); // Och lägger till dem i listan allProducts
            }

        }
        catch (IOException error){
            System.out.println("Kan inte läsa in listan");
        }

    }

}
        
      // Förtydligande på vad som händer                                                    Index0                 index1              index2       osv
      // Rad 15: Hämtar alla rader till en List = eachProduct                          {" Kaffe;20;0.12" ,    "Daim;10;0.12" ,      "Chips;25;0.12", osv }


      // Rad 16: Splitar varje index på ";" och sparar i en array = eachVariable {{"Kaffe", "20", "0.12"}, {"Daim", "10", "0.12"} , {"Chips", "25", "0.12"}} 

      // eachVariable    Index 0      index 1     index 2
      //                {"Kaffe",      "20",    "0.12"}
      
      // For-each-loopen går igenom varje rad (eachProduct) i listan, delar raden i eachVariable 
      // och deklarerar name = eachVariable[0], price = eachVariable[1], moms = eachVariable[2] för varje produkt

