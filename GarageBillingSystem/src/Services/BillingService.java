package Services;

import config.DBconfig;
import entities.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingService {
    public CustomerService  cs = new CustomerService();
    public InvoiceService is = new InvoiceService();


    public void createinvoice(int custumerid, int vehicleid , List<Integer> serviceIDs) throws SQLException
    {
        for(int serviceid: serviceIDs)
        {
            is.addInvoice(new Invoice(0,custumerid,vehicleid,serviceid));
        }
        System.out.println("Invoice generated successfully");
    }

    public void showallinvoices() throws SQLException
    {
        List<Invoice> invoices = is.getAllInvoices();
        for(Invoice invoice: invoices)
        {
            System.out.println(invoice);
        }
    }
    public void showallinvoicesbycustomerID() throws SQLException
    {
        List<Invoice> invoices = is.getAllInvoicesByCustomerId();
        for(Invoice invoice: invoices)
        {
            System.out.println(invoice);
        }
    }
}
