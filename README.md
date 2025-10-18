
## Folder Structure

Main startar hela programmet

Frames tillhandahåller allt som gäller GUI, skapar frame, labels knappar och diverse ytor

Product / ProductDatabase tar hand om att skapa alla produkter 

Cashregister skulle man kunna kalla kärnan i programmet. Först och främst initierar/startar den alla andra klasser
Den tar även hand om alla "integrationer" på GUI'n. Dvs vad som händer när man trycker på "X , Y , Z"

Methods tar hand om den övergribande logiken, funktioner / metoder, variablar och gör alla uträckningar som sedan skickas vidare till de andra klasserna

Receipt ansvarar för att skapa själva kvittot, att skapa alla kvitto rader samt att spara dem i en kvitto lista (Receiptrow)


**VG krav**
**Kvittonummer ska räknas upp, datum och tid ska vara aktuella vid kvittostart (första produkten som ”Add”-as)**
Har lagt till det i slutet av kvittot istället. Då det när mer likt verkligenheten, man får tid för när kvittot/köpet slutfördes inte på börjades.


**Total på kvittot ska uppdateras varje gång man lägger till en produkt:**

Har lagt till en ruta intill Add/Pay där hela tiden den nuvarande totalen uppdateras. 
Även här mer verklighets troget, (Jobbat i butik på olika ställen sammanlagt över 7 år) 
*skulle kunna lägga till det på kvittot istället och ta bort den raden för varje ny produkt som läggs till och skriva ut den igen fast uppdaterad total.
förbätterings-potensial ha en ruta för aktuella momsen


**OOP – jag vill se Receipt class med List<ReceiptRow>**
Så som programmet körs nu så sparas hela kvittot, allt från Start text "Stefans Supershop" , alla tillagda produkter och slut rad med alla totalkostander och välkommen åter text, samt "Skrivs ut i terminalen" -> "fysikt kvitto som skrivs ut"

**Hämta produkter från en FIL, och antalet knappar osv ska ju skapas dynamiskt utifrån filen** 
Alla produkter hämtas från en txt fil i ProductDatabase och skapas dynamiskt efter den i frames.


**skriva ut MOMS enl (japp alla produkter ska ha en MOMSSATS property, ex 12 eller 25% ) etc**
check



**Övrig förbättring-potensial** 
"private void addButtonClicked()" har lite väl mycket logik, flytta ur en del till en egen metod
Lägga till "Töm" knappen nere vid Pay / Add / Remove
Lägga till en knappt för att helt tömma / avbryta nuvarande kvitto

Snygga till utskrift för raderna på kvittot tex:
Vara              Antal     Pris       Total

Nalle                1 *     125         125.0 SEK
Moms                 1 *     25%        31,25 SEK

Yoghurt              1 *     20         20.0 SEK
Moms                 1 *     12%        2,40 SEK

Moms%          Moms          Netto         Brutto
 12%          2,40            17,60        20,00
 25%          31,25            93,75       125,00

Så ut skriften istället blir så här:
Vara              Antal     Pris       Total

Nalle                1 *     125        125.0 SEK
Moms                 1 *     25%        31,25 SEK


Yoghurt              1 *     20         20.0 SEK
Moms                 1 *     12%        2,40 SEK



Moms%          Moms          Netto         Brutto
 12%          2,40            17,60        20,00
 25%          31,25           93,75        125,00

