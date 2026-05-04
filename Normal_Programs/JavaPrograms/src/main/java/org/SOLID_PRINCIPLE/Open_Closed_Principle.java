package org.SOLID_PRINCIPLE;
interface InvoiceDAO{
    public void save(MarkerInvoice markerInvoice);
}
class savingFileToDb implements  InvoiceDAO{

    @Override
    public void save(MarkerInvoice markerInvoice) {
        // saving file to DB.
    }
}
class FileInvoiceDAO implements InvoiceDAO{

    @Override
    public void save(MarkerInvoice markerInvoice) {
        // saving the details in form of file.
    }
}
public class Open_Closed_Principle {
    public static void main(String[] args) {

    }
}
