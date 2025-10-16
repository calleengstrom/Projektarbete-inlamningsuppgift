
## Folder Structure

Main startar hela programmet

Frames tillhandahåller allt som gäller GUI, skapar frame, labels knappar och diverse ytor

Product / ProductDatabase tar hand om att skapa alla produkter 

Cashregister skulle man kunna kalla kärnan i programmet. Först och främst initierar/startar den alla andra klasser
Den tar även hand om alla "integrationer" på GUI'n. Dvs vad som händer när man trycker på "X , Y , Z"

Methods tar hand om den övergribande logiken, funktioner / metoder, variablar och gör alla uträckningar som sedan skickas vidare till de andra klasserna

Receipt ansvarar för att skapa själva kvittot, att skapa alla kvitto rader samt att spara dem i en kvitto lista (Receiptrow)
