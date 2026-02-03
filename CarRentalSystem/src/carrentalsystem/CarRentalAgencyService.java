package carrentalsystem;

import java.util.ArrayList;
import java.util.List;

public class CarRentalAgencyService {

    private List<Car> cars;
    private List<Customer> customers;

    public CarRentalAgencyService() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
        System.out.println("Car added: " + car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer added: " + customer);
    }

    public void listAvailableCars() {
        System.out.println("Available Cars:");
        boolean anyAvailable = false;
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println(car);
                anyAvailable = true;
            }
        }
        if (!anyAvailable) {
            System.out.println("No cars available right now.");
        }
    }

    public boolean rentCar(String registrationNumber, String customerId) {
        Car carToRent = null;
        for (Car car : cars) {
            if (car.getRegistrationNumber().equalsIgnoreCase(registrationNumber)) {
                carToRent = car;
                break;
            }
        }
        if (carToRent == null) {
            System.out.println("Car not found.");
            return false;
        }
        if (!carToRent.isAvailable()) {
            System.out.println(carToRent + " is already rented.");
            return false;
        }

        Customer rentingCustomer = null;
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(customerId)) {
                rentingCustomer = c;
                break;
            }
        }
        if (rentingCustomer == null) {
            System.out.println("Customer not found.");
            return false;
        }

        carToRent.setAvailable(false);
        System.out.println(carToRent + " has been rented to " + rentingCustomer + ".");
        return true;
    }

    public boolean returnCar(String registrationNumber) {
        for (Car car : cars) {
            if (car.getRegistrationNumber().equalsIgnoreCase(registrationNumber)) {
                if (!car.isAvailable()) {
                    car.setAvailable(true);
                    System.out.println(car + " has been returned and is now available.");
                    return true;
                } else {
                    System.out.println(car + " was not rented.");
                    return false;
                }
            }
        }
        System.out.println("Car not found.");
        return false;
    }

    public static void main(String[] args) {
        CarRentalAgencyService rentalSystem = new CarRentalAgencyService();

        rentalSystem.addCar(new Car("Toyota", "Harrier", "KDQ531"));
        rentalSystem.addCar(new Car("Honda", "Vezel", "KDW789"));

        rentalSystem.addCustomer(new Customer("Patrick Dogu", "C-01"));
        rentalSystem.addCustomer(new Customer("Bruno Fernandez", "C-02"));

        rentalSystem.listAvailableCars();
        
        rentalSystem.rentCar("KDQ531", "C-01");
        rentalSystem.rentCar("KDW789", "C-02");

        rentalSystem.rentCar("KDQ531", "C-02");

        rentalSystem.returnCar("KDQ531");

        rentalSystem.listAvailableCars();
    }
}