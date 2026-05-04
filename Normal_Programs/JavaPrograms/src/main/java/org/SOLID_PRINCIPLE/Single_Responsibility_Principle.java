package org.SOLID_PRINCIPLE;
class Marker{
    String color;
    int price;
    String brand;

    public Marker(String color, int price, String brand) {
        this.color = color;
        this.price = price;
        this.brand = brand;
    }
}
class MarkerInvoice{
    Marker marker;
    int quantity;

    public MarkerInvoice(Marker marker, int quantity) {
        this.marker = marker;
        this.quantity = quantity;
    }
    public int calculatePrice(){
        //calculating the cost of the marker.
        int cost = ((marker.price) * this.quantity);
        return cost;
    }
    public void savingToDb(){
        //saving the marker details inside the database.
        System.out.println("Saving the Marker Details in DB!!!");
    }
    public void printingInvoice(){
        System.out.println("Printing Invoice!!!");
    }
}
class InvoiceToDb{
    MarkerInvoice markerInvoice;

    public InvoiceToDb(MarkerInvoice markerInvoice) {
        this.markerInvoice = markerInvoice;
    }
    public void saveToDb(){
        // saving the file to DB.
        System.out.println("saving to Data Base!!!!");
    }
}
class InvoicePrinting{
    MarkerInvoice markerInvoice;

    public InvoicePrinting(MarkerInvoice markerInvoice){
        this.markerInvoice = markerInvoice;
    }
    public void printingInvoice(){
        //printing the invoice of the marker.
        System.out.println("Printing the invoice!!!");
    }
}
public class Single_Responsibility_Principle {
    public static void main(String[] args) {
        InvoicePrinting printing = new InvoicePrinting(new MarkerInvoice(new Marker("Red", 30, "Apsara"), 4));
        printing.printingInvoice();
        InvoiceToDb db = new InvoiceToDb(new MarkerInvoice(new Marker("Red", 30, "Apsara"), 4));
        db.saveToDb();
    }
}
