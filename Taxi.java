//Sabtiah Asad 1221960
package phaseTwo;

public class Taxi {
	private String taxiName;
	private Driver driver; 
	private Passenger[] passengers;
	
	 public Taxi(String taxiName, Driver driver) {
	        this.taxiName = taxiName;
	        this.driver = driver;
	        this.passengers = new Passenger[7]; //the 7 from phase 1 
	    }
	
	
	public String getTaxiName() {
		return taxiName;
	}
	public Driver getDriver() {
		return driver;
	}
	public Passenger[] getPassengers() {
		return passengers;
	}
	 public void reserveSeat(int seat, Passenger passenger) throws InvalidReservationException {
	        if (seat < 0 || seat > 6) {
	            throw new InvalidReservationException("Sorry! Invalid seat number. Must be between 1 and 7.");
	        }
	        if (passengers[seat] != null) {
	            throw new InvalidReservationException("Seat " + (seat + 1) + " is already reserved.");
	        }
	        passengers[seat] = passenger;
	    }

	    public void cancelSeat(int seat) throws InvalidReservationException {
	        if (seat < 0 || seat > 6) {
	            throw new InvalidReservationException("Invalid seat number. Must be between 1 and 7.");
	        }
	        if (passengers[seat] == null) {
	            throw new InvalidReservationException("Seat " + (seat + 1) + " is already empty.");
	        }
	        passengers[seat] = null;
	    }

	    public void printTaxiInfo() {
	        System.out.println("Taxi  : " + taxiName);
	        System.out.println("Driver: " + driver.getFirstName() + " " + driver.getLastName()
	                         + " | License: " + driver.getLicenseID());
	        System.out.println("Reserved Seats: " + countReservedSeats() + "/7");

	        for (int i = 0; i < 7; i++) {
	            if (passengers[i] == null) {
	                System.out.println("  Seat " + (i + 1) + ": Empty");
	            } else {
	                System.out.println("  Seat " + (i + 1) + ":");
	                passengers[i].printPassengerInfo();
	            }
	        }
	    }

	    public int countReservedSeats() {
	        int count = 0;
	        for (int i = 0; i < passengers.length; i++) {
	            if (passengers[i] != null) count++;
	        }
	        return count;
	    }	
}
