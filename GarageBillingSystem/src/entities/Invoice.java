package entities;

public class Invoice {
    private int id ;
    private int customerId;
    private int VehicleID;
    private int serviceID;

    //constructor

    public Invoice(int id, int customerId, int vehicleID, int serviceID) {
        this.id = id;
        this.customerId = customerId;
        VehicleID = vehicleID;
        this.serviceID = serviceID;
    }


    //Getter Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getVehicleID() {
        return VehicleID;
    }

    public void setVehicleID(int vehicleID) {
        VehicleID = vehicleID;
    }


    public int getServiceID() {
        return serviceID;
    }

    public void setServiceID(int serviceID) {
        this.serviceID = serviceID;
    }
    //To String


    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", VehicleID=" + VehicleID +
                ", serviceID=" + serviceID +
                '}';
    }
}
