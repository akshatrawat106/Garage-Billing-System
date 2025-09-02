package entities;

public class Customers {
    private int id ;
    private String name;
    private String phone;


    //Generate the constructor

    public Customers(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    //Create the getter and setter to get and set the values

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    //To string method

    @Override
    public String toString() {
        return "Customer ID = "+ id +"Name =" +name + "Phone no = "+ phone;
    }
}
