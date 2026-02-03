package carrentalsystem;

public class Car {

    private String make;
    private String model;
    private String registrationNumber;
    private boolean isAvailable;

    public Car(String make, String model, String registrationNumber) {
        this.make = make;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.isAvailable = true;
    }

    public String getMake() { 
        return make; 
    }
    public String getModel() {
        return model; 
    }
    public String getRegistrationNumber() { 
        return registrationNumber;
    }
    public boolean isAvailable() { 
        return isAvailable; 
    }
    public void setAvailable(boolean available) { 
        isAvailable = available; 
    }

    @Override
    public String toString() {
        return make + " " + model + " " + registrationNumber;
    }
}
