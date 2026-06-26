//Sabtiah Asad 1221960
package phaseTwo;

public class Driver extends Person{
	private String licenseID;
	
	 public Driver(String firstName, String lastName, String palestinianID, String licenseID) {
	        super(firstName, lastName, palestinianID);
	        this.licenseID = licenseID;
	    }

	 public String getLicenseID() {
		 return licenseID;
	 }

	 public void setLicenseID(String licenseID) {
		 this.licenseID = licenseID;
	 }

	  @Override
	    public String getRole() {
	        return "Driver";
	    }

	  @Override
	  public String toString() {
		  return "Driver [firstName=" + firstName + ", lastName=" + lastName +
			       ", palestinianID=" + palestinianID + ", licenseID=" + licenseID + "]";
	  }
	
}
