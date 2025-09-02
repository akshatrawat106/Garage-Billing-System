import Services.BillingService;
import Services.CustomerService;
import entities.Customers;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.lang.System.exit;

public class app {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();
        while (true) {
            System.out.println("1.Add a Customer \n2. Generate Invoice \n3.Show Invoice \n4.Print Invoice By CustomerID \n5.Exit");
            int ch =  sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter Customer Name");
                    String name  = sc.next();
                    System.out.println("Enter Customer Phone");
                    String phone = sc.next();
                    service.cs.AddCustomer(new Customers(0,name,phone));
                    break;
                    case 2:
                        System.out.println("Enter Customer Id");
                        int cusid = sc.nextInt();
                        System.out.println("Enter Vehicle ID");
                        int vehicleid = sc.nextInt();
                        System.out.println("Enter Number of services");
                        int numservices = sc.nextInt();
                        List<Integer> services = new ArrayList<>();
                        for(int i=0;i<numservices;i++)
                        {
                            System.out.println("Enter Service ID");
                            services.add(sc.nextInt());
                        }
                        service.createinvoice(cusid,vehicleid,services);
                        break;
                        case 3:
                            service.showallinvoices();
                            break;
                            case 4:
                                service.showallinvoicesbycustomerID();
                                break;
                                case 5:
                                    exit(0);
                default:
                        System.out.println("Invalid choice");
            }
        }
    }
}
