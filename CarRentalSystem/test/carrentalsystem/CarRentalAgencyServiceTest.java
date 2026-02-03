package carrentalsystem;

class CarRentalAgencyServiceTest {

    public static void runManualTests() {
        System.out.println("\n=== RUNNING MANUAL TESTS ===");

        CarRentalAgencyService rentalSystem = new CarRentalAgencyService();
        rentalSystem.addCar(new Car("Toyota", "Harrier", "KDQ531"));
        rentalSystem.addCar(new Car("Honda", "Vezel", "KDW789"));
        rentalSystem.addCustomer(new Customer("Patrick Dogu", "C-01"));
        rentalSystem.addCustomer(new Customer("Bruno Fernandez", "C-02"));

        System.out.println("Test 1: Rent KDQ531 to C-01");
        boolean rent1 = rentalSystem.rentCar("KDQ531", "C-01");
        System.out.println("Expected: true, Actual: " + rent1);

        System.out.println("Test 2: Rent KDQ531 to C-02");
        boolean rent2 = rentalSystem.rentCar("KDQ531", "C-02");
        System.out.println("Expected: false, Actual: " + rent2);

        System.out.println("Test 3: Return KDQ531");
        boolean ret1 = rentalSystem.returnCar("KDQ531");
        System.out.println("Expected: true, Actual: " + ret1);

        System.out.println("Test 4: Return KDQ531 again");
        boolean ret2 = rentalSystem.returnCar("KDQ531");
        System.out.println("Expected: false, Actual: " + ret2);

        System.out.println("Test 5: Rent INVALID to C-01");
        boolean rent3 = rentalSystem.rentCar("INVALID", "C-01");
        System.out.println("Expected: false, Actual: " + rent3);

        System.out.println("=== MANUAL TESTS FINISHED ===\n");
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

        runManualTests();
    }
}
