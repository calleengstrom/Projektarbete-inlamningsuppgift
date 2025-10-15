package KassaSystem;



public class Main{
    public static void main(String[] args){
        CashRegister display = new CashRegister();
        Methods methods = new Methods(display);
        methods.startNewReceipt();
    }
}