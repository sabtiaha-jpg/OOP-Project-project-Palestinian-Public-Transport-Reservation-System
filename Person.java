//Sabtiah Asad 1221960
package phaseTwo;

public abstract class Person {
	protected String firstName;
	protected String lastName;
	protected String palestinianID;
	
	
	public Person(String firstName, String lastName, String palestinianID) {
		this.firstName = firstName;
        this.lastName = lastName;
        this.palestinianID = palestinianID;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getPalestinianID() {
		return palestinianID;
	}


	public void setPalestinianID(String palestinianID) {
		this.palestinianID = palestinianID;
	}
	
	public abstract String getRole();
	
	@Override
	public String toString() {
	    return "Person [firstName=" + firstName + ", lastName=" + lastName + 
	           ", palestinianID=" + palestinianID + ", role=" + getRole() + "]";
	}
	
}
