package Services;
import config.DBconfig;
import entities.Customers;
import entities.Invoice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvoiceService {
    public void addInvoice(Invoice inv) throws SQLException {
        Connection con = DBconfig.getConnection();
        String query = "INSERT INTO invoice(cust_id,veh_id,serv_id) values (?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, inv.getCustomerId());
        ps.setInt(2, inv.getVehicleID());
        ps.setInt(3,inv.getServiceID());

        ps.executeUpdate();
        ps.close();
        con.close();
    }
    public List<Invoice> getAllInvoices() throws SQLException {
        List<Invoice> inv_list = new ArrayList<>();
        Connection con  =  DBconfig.getConnection();
        Statement st= con.createStatement();
        String query = "SELECT * FROM invoice ";
        ResultSet rs = st.executeQuery(query);
        while(rs.next())
        {
            inv_list.add(new Invoice(rs.getInt("inv_id"),rs.getInt("cust_id"),rs.getInt("veh_id"),rs.getInt("serv_id")));
        }

        return inv_list;
    }

    public List<Invoice> getAllInvoicesByCustomerId() throws SQLException
    {
        List<Invoice> inv_list = new ArrayList<>();
        Connection con  =  DBconfig.getConnection();
        Statement st= con.createStatement();
        System.out.println("Enter Customer ID");
        Scanner sc = new Scanner(System.in);
        int ID = sc.nextInt();
        String query = "SELECT * FROM invoice WHERE cust_id="+ID;
        ResultSet rs = st.executeQuery(query);
        while(rs.next())
        {
            inv_list.add(new Invoice(rs.getInt("inv_id"),rs.getInt("cust_id"),rs.getInt("veh_id"),rs.getInt("serv_id")));
        }
        return inv_list;
    }
}
