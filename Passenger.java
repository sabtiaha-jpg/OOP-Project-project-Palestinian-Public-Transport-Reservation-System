//Sabtiah Asad 1221960
package phaseTwo;

public class Passenger extends Person implements Payable{
	
	private String departureCity;
    private String destinationCity;
    
    public Passenger(String firstName, String lastName, String palestinianID,
            String departureCity, String destinationCity) {

    	super(firstName, lastName, palestinianID); // from Person
    	this.departureCity = departureCity;
    	this.destinationCity = destinationCity;
}
    @Override
    public String getRole() {
        return "Passenger";
    }
    
	public String getDepartureCity() {
		return departureCity;
	}

	public void setDepartureCity(String departureCity) {
		this.departureCity = departureCity;
	}

	public String getDestinationCity() {
		return destinationCity;
	}

	public void setDestinationCity(String destinationCity) {
		this.destinationCity = destinationCity;
	}

	@Override
	public double calculateFare() {

	    if (departureCity.equalsIgnoreCase("Hebron")
	            && destinationCity.equalsIgnoreCase("Ramallah")) {
	        return 25;
	    }

	    if (departureCity.equalsIgnoreCase("Jenin")
	            && destinationCity.equalsIgnoreCase("Ramallah")) {
	        return 30;
	    }

	    if (departureCity.equalsIgnoreCase("Jerusalem")
	            && destinationCity.equalsIgnoreCase("Ramallah")) {
	        return 15;
	    }

	    return 0; // if route is not known
	}
	public void printPassengerInfo() {
	    System.out.println(toString());
	    System.out.println("  Fare : " + calculateFare() + " NIS");
	}
	
	@Override
	public String toString() {
	    return "Passenger [firstName=" + firstName + ", lastName=" + lastName +
	           ", palestinianID=" + palestinianID + ", departureCity=" + departureCity +
	           ", destinationCity=" + destinationCity + ", fare=" + calculateFare() + " NIS]";
	}
	
}
