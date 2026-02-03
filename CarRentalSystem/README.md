@Author: Hilary  
@Email: larytechnologies@gmail.com

# CAR RENTAL SYSTEM
A simple console based car rental system applcation in Java.  
Allows adding cars, adding customers, renting cars, returning cars, and listing available cars.

---
## Features
- Add cars to the system (e.g., Toyota Harrier, Honda Vezel)
- Add customers (e.g., Patrick Dogu, Bruno Fernandez)
- Rent a car to a customer
- Return a car
- Prevent renting already rented cars
- Prevent returning cars that were not rented
- Tests. No test libraries but Manual tests included to check functionality of various methods

---
## How to Run [Open cmd and navigate to project directory]
1. Compile all Java files:
------------------------------
javac -d build\classes src\carrentalsystem\*.java test\carrentalsystem\CarRentalAgencyServiceTest.java

2. Run the main test class:
------------------------------
java -cp build\classes carrentalsystem.CarRentalAgencyServiceTest


## Console Output
Car added: Toyota Harrier KDQ531
Car added: Honda Vezel KDW789
Customer added: Patrick Dogu ID: C-01
Customer added: Bruno Fernandez ID: C-02
Available Cars:
Toyota Harrier KDQ531
Honda Vezel KDW789
Toyota Harrier KDQ531 has been rented to Patrick Dogu
Honda Vezel KDW789 has been rented to Bruno Fernandez
Toyota Harrier KDQ531 is already rented
Toyota Harrier KDQ531 has been returned and is now available
Available Cars:
Toyota Harrier KDQ531

=== RUNNING MANUAL TESTS ===
Test 1: Rent KDQ531 to C-01 -> true
Test 2: Rent KDQ531 to C-02 -> false
Test 3: Return KDQ531 -> true
Test 4: Return KDQ531 again -> false
Test 5: Rent INVALID to C-01 -> false
=== MANUAL TESTS FINISHED ===

⚠️Note: After modifying car models or customer details, make sure to recompile all .java files so as to apply the changes in output.