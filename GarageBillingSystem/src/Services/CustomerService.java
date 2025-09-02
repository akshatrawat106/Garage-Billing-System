package Services;

import config.DBconfig;
import entities.Customers;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    public void AddCustomer(Customers  customers) throws SQLException {
        Connection con = DBconfig.getConnection();
        String query = "INSERT INTO customers (cname,phone) values (?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, customers.getName());
        ps.setString(2, customers.getPhone());

        ps.executeUpdate();
        ps.close();
        con.close();
    }
    public List<Customers> getAllCustomers() throws SQLException {
        List<Customers> cus_list = new ArrayList<>();
        Connection con  =  DBconfig.getConnection();
        Statement st= con.createStatement();
        String query = "SELECT * FROM customers ";
        ResultSet rs = st.executeQuery(query);
        while(rs.next())
        {
            cus_list.add(new Customers(rs.getInt("id"),rs.getString("name"),rs.getString("phone")));
        }

        return cus_list;
    }


}
