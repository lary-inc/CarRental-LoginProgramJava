package carrentalsystem;

public class Customer {
    
    private String name;
    private String id;

    public Customer(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { 
        return name; 
    }
    public String getId() { 
        return id; 
    }

    @Override
    public String toString() {
        return name + " ID: " + id + "";
    }
}
