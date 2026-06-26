//Sabtiah Asad 1221960
package phaseTwo;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.FileNotFoundException;

public class ReservationSystem {
    Scanner input = new Scanner(System.in);

    private static final String TXT_FILE = "reservations.txt";

    //Task 3
    Taxi[] taxis = new Taxi[3];

    //Task 7 Person array stores both Passengers and Drivers for polymorphism
    Person[] allPersons = new Person[24];
    int personCount = 0;

    String[] departureCities = { "Hebron", "Jenin", "Jerusalem" };

    public static void main(String[] args) {
        ReservationSystem system = new ReservationSystem();
        system.createTaxis();
        system.loadFromFile();  // Task 6
        system.menu();
    }

    //Creates 3 drivers and assigns each to a taxi
    public void createTaxis() {
        Driver driver1 = new Driver("Saja",    "Asad",    "122110804", "DRV-1444");
        Driver driver2 = new Driver("Manal",   "Hammad",  "975311357", "DRV-1333");
        Driver driver3 = new Driver("Sabtiah", "Mohamad", "103110103", "DRV-1222");

        taxis[0] = new Taxi("Hebron -> Ramallah",    driver1);
        taxis[1] = new Taxi("Jenin -> Ramallah",     driver2);
        taxis[2] = new Taxi("Jerusalem -> Ramallah", driver3);

        //holds all people in system (Driver or Passenger)
        allPersons[0] = driver1;
        allPersons[1] = driver2;
        allPersons[2] = driver3;
        personCount = 3;
    }

    //Main menu
    public void menu() {
        int choice = 0;

        do {
            System.out.println("\nWelcome to BZU Transport System");
            System.out.println("1) Reserve a seat");
            System.out.println("2) Cancel reservation");
            System.out.println("3) Search passenger by name");
            System.out.println("4) Search passenger by ID");
            System.out.println("5) Display passenger in a seat");
            System.out.println("6) Print all reservations");
            System.out.println("7) Display taxi statistics");
            System.out.println("8) Display drivers information");
            System.out.println("9) Save data to file");
            System.out.println("10) Load data from file");
            System.out.println("11) Exit");
            System.out.print("Please Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                reserveSeat();
            } else if (choice == 2) {
                cancelReservation();
            } else if (choice == 3) {
                searchByName();
            } else if (choice == 4) {
                searchByID();
            } else if (choice == 5) {
                displaySeat();
            } else if (choice == 6) {
                printAll();
            } else if (choice == 7) {
                displayStatistics();
            } else if (choice == 8) {
                displayDrivers();
            } else if (choice == 9) {
                saveToFile();
            } else if (choice == 10) {
                loadFromFile();
            } else if (choice == 11) {
                System.out.println("Save data before exit...");
                saveToFile();
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 11);
    }

    //Task 5: Exception handling
    public void reserveSeat() {
        System.out.println("\nSelect Taxi:");
        printTaxiMenu();

        try {
            System.out.print("Enter taxi number (1-3): ");
            int taxiIndex = Integer.parseInt(input.nextLine().trim()) - 1;

            //Task 5: Taxi number is invalid
            if (taxiIndex < 0 || taxiIndex > 2) {
                throw new InvalidReservationException("Oops...Invalid taxi number. Must be 1, 2, or 3.");
            }

            System.out.print("Please Enter seat number (1-7): ");
            int seatIndex = Integer.parseInt(input.nextLine().trim()) - 1;

            //Task 5: Seat number is invalid
            if (seatIndex < 0 || seatIndex > 6) {
                throw new InvalidReservationException("oops...Invalid seat number. Must be between 1 and 7.");
            }

            if (isTaxiFull(taxiIndex)) {
                throw new InvalidReservationException("Sorry, this taxi is fully booked!");
            }

            //Task 5: Seat is already reserved
            if (taxis[taxiIndex].getPassengers()[seatIndex] != null) {
                throw new InvalidReservationException("Seat " + (seatIndex + 1) + " is already reserved.");
            }

            //Task 4: Validate name
            System.out.print("Enter first name: ");
            String firstName = input.nextLine().trim();
            if (!isValidName(firstName)) {
                System.out.println("oops...Invalid first name. Must be at least 3 letters only.");
                return;
            }

            System.out.print("Enter last name: ");
            String lastName = input.nextLine().trim();
            if (!isValidName(lastName)) {
                System.out.println("oops...Invalid last name. Must be at least 3 letters only.");
                return;
            }

            //Task 4: Validate Palestinian ID using regex (calls helper 3)
            System.out.print("Enter Palestinian ID (9 digits): ");
            String id = input.nextLine().trim();

            //Task 5: ID format is invalid
            if (!isValidID(id)) {
                throw new InvalidReservationException("Invalid ID. Must be exactly 9 digits.");
            }

            //Create passenger and reserve the seat
            Passenger passenger = new Passenger(firstName, lastName, id, departureCities[taxiIndex], "Ramallah");
            taxis[taxiIndex].reserveSeat(seatIndex, passenger);

            //Add new passenger to Person array(polymorphism)
            if (personCount < allPersons.length) {
                allPersons[personCount++] = passenger;
            }

            System.out.println("Reservation successful! Fare: " + passenger.calculateFare() + " NIS");

        } catch (InvalidReservationException e) {
            System.out.println("Reservation Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Please enter valid numbers.");
        } finally {
            System.out.println("[Reservation process completed]");
        }
    }
    
    //Cancel a reservation
    public void cancelReservation() {
        System.out.println("\nSelect Taxi:");
        printTaxiMenu();

        System.out.print("Enter taxi number (1-3): ");
        int taxiIndex = input.nextInt() - 1;

        System.out.print("Enter seat number (1-7): ");
        int seatIndex = input.nextInt() - 1;
        input.nextLine();

        if (taxiIndex < 0 || taxiIndex > 2 || seatIndex < 0 || seatIndex > 6) {
            System.out.println("Invalid input.");
            return;
        }

        Passenger p = taxis[taxiIndex].getPassengers()[seatIndex];
        if (p != null) removeFromPersonArray(p);

        try {
            taxis[taxiIndex].cancelSeat(seatIndex);
            System.out.println("Reservation cancelled successfully.");
        } catch (InvalidReservationException e) {
            System.out.println("Cancellation Error: " + e.getMessage());
        }
    }

    //Search passenger by first or last name
    public void searchByName() {
        System.out.print("Enter name to search: ");
        String name = input.nextLine().trim();
        boolean isFound = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 7; j++) {
                Passenger passenger = taxis[i].getPassengers()[j];
                if (passenger != null &&
                   (passenger.getFirstName().equalsIgnoreCase(name) ||
                    passenger.getLastName().equalsIgnoreCase(name))) {
                    System.out.println("\nFound in Taxi: " + taxis[i].getTaxiName() + ", Seat: " + (j + 1));
                    passenger.printPassengerInfo();
                    isFound = true;
                }
            }
        }

        if (!isFound) System.out.println("No passenger found with that name.");
    }

    //Search passenger by Palestinian ID
    public void searchByID() {
        System.out.print("Enter ID to search: ");
        String id = input.nextLine().trim();
        boolean isFound = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 7; j++) {
                Passenger passenger = taxis[i].getPassengers()[j];
                if (passenger != null && passenger.getPalestinianID().equals(id)) {
                    System.out.println("\nFound in Taxi: " + taxis[i].getTaxiName() + ", Seat: " + (j + 1));
                    passenger.printPassengerInfo();
                    isFound = true;
                }
            }
        }

        if (!isFound) System.out.println("No passenger found with that ID.");
    }
    
    //Display the passenger in a specific seat
    public void displaySeat() {
        printTaxiMenu();

        System.out.print("Enter taxi number (1-3): ");
        int taxiIndex = input.nextInt() - 1;

        System.out.print("Enter seat number (1-7): ");
        int seatIndex = input.nextInt() - 1;
        input.nextLine();

        if (taxiIndex < 0 || taxiIndex > 2 || seatIndex < 0 || seatIndex > 6) {
            System.out.println("Invalid input.");
            return;
        }

        Passenger passenger = taxis[taxiIndex].getPassengers()[seatIndex];
        if (passenger == null) {
            System.out.println("Seat " + (seatIndex + 1) + " is empty.");
        } else {
            passenger.printPassengerInfo();
        }
    }

    //Print all reservations of all Taxis 
    public void printAll() {
        System.out.println("\nAll Reservations");
        for (int i = 0; i < 3; i++) {
            System.out.println(taxis[i].getTaxiName() );
            taxis[i].printTaxiInfo();
        }
    }

    //Custom feature: Most occupied taxi
    public void displayStatistics() {
        System.out.println("\nTaxi Statistics");
        int busiestTaxi = 0;

        for (int i = 0; i < 3; i++) {
            int reserved = taxis[i].countReservedSeats();
            int available = 7 - reserved;

            System.out.println("\nTaxi: " + taxis[i].getTaxiName());
            System.out.println("  Reserved : " + reserved + "/7");
            System.out.println("  Available: " + available);

            //See which taxi is most busiest
            if (reserved > taxis[busiestTaxi].countReservedSeats()) {
                busiestTaxi = i;
            }
        }

        //Show most occupied taxi
        System.out.println("\nMost Occupied Taxi: " + taxis[busiestTaxi].getTaxiName()
                         + " (" + taxis[busiestTaxi].countReservedSeats() + " passengers)");
    }
    
    //Menu 8 
    public void displayDrivers() {
        System.out.println("\nDriver Information");

        //Loop through all people stored in the Person array
        for (int i = 0; i < personCount; i++) {
        	//check if person is a Driver using getRole()=polymorphism
            if (allPersons[i] != null && allPersons[i].getRole().equals("Driver")) {
                System.out.println("\n" + allPersons[i].toString());
            }
        }
    }

    //Menu 9 save data to reservations.txt
    public void saveToFile() {
        //PrintWriter writes text to the file
        try (PrintWriter writer = new PrintWriter(new FileWriter(TXT_FILE))) {
            //Loop through all taxis and seats
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 7; j++) {
                    Passenger passenger = taxis[i].getPassengers()[j];
                    //Only save if seat is not empty
                    if (passenger != null) {
                        //Save each passenger on one line
                        writer.println(i + "," + j + "," +
                                 passenger.getFirstName() + "," +
                                 passenger.getLastName() + "," +
                                 passenger.getPalestinianID() + "," +
                                 passenger.getDepartureCity() + "," +
                                 passenger.getDestinationCity());
                    }
                }
            }

            System.out.println("Data saved to " + TXT_FILE + " successfully.");

        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    
    //Menu 10: Load data from reservations.txt using Scanner
    public void loadFromFile() {
        File file = new File(TXT_FILE);

        if (!file.exists()) return;

        try (Scanner fileScanner = new Scanner(file)) {

            //Clear current passengers before loading
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 7; j++) {
                    taxis[i].getPassengers()[j] = null;
                }
            }
            //Keep drivers in Person array, reset passenger count to 3
            personCount = 3;

            int loaded = 0;

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length != 7) continue;

                int taxiIndex      = Integer.parseInt(data[0]);
                int seatIndex      = Integer.parseInt(data[1]);
                String firstName   = data[2];
                String lastName    = data[3];
                String id          = data[4];
                String departure   = data[5];
                String destination = data[6];

                if (taxiIndex < 0 || taxiIndex > 2 || seatIndex < 0 || seatIndex > 6) continue;

                //Create passenger from file data and place in correct seat
                Passenger passenger = new Passenger(firstName, lastName, id, departure, destination);
                taxis[taxiIndex].getPassengers()[seatIndex] = passenger;

                //Add loaded passenger to Person array
                if (personCount < allPersons.length) {
                    allPersons[personCount++] = passenger;
                }

                loaded++;
            }

            System.out.println("Loaded " + loaded + " reservation(s) from " + TXT_FILE + ".");

        } catch (FileNotFoundException e) {
            System.out.println("oops...File not found: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("sorry...Error loading file: " + e.getMessage());
        }
    }
    
    //Helper 1: Prints the taxi selection menu
    public void printTaxiMenu() {
        System.out.println("1) Hebron -> Ramallah");
        System.out.println("2) Jenin -> Ramallah");
        System.out.println("3) Jerusalem -> Ramallah");
    }

    //Helper 2: Validates name - letters only, minimum 3 characters
    public boolean isValidName(String name) {
        return name != null && name.matches("[a-zA-Z]{3,}");
    }

    //Helper 3: Validates Palestinian ID - must be exactly 9 digits
    public boolean isValidID(String id) {
        return id != null && id.matches("\\d{9}");
    }

    //Helper 4: Validates driver license format DRV-1234
    public boolean isValidLicense(String license) {
        return license != null && license.matches("DRV-\\d{4}");
    }

    //Helper 5: Checks if a Palestinian ID already exists in any taxi
    public boolean isDuplicateID(String id) {
        for (int i = 0; i < 3; i++) {
            for (Passenger p : taxis[i].getPassengers()) {
                if (p != null && p.getPalestinianID().equals(id)) return true;
            }
        }
        return false;
    }

    //Helper 6: Removes a passenger from the Person array (called in cancelReservation())
    public void removeFromPersonArray(Person passenger) {
        for (int i = 0; i < personCount; i++) {
            if (allPersons[i] == passenger) {
                allPersons[i] = null;
                return;
            }
        }
    }

    //Helper 7: Checks if a taxi is full (called in reserveSeat())
    public boolean isTaxiFull(int taxiIndex) {
        return taxis[taxiIndex].countReservedSeats() == 7;
    }
}