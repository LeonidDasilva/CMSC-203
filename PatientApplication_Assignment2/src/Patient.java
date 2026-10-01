/*
 * This class is meant to get all of the relevant information for the patient
 * 
 * Important functions of class:
 * Collect information about the patient
 * Format information about the patient
 * Validate phone number of patient and emergency contact
 * 
 * Important clarification:
 *  For some methods the abbreviation  "emrg" is used in place of "emergency" for efficiency
 */


public class Patient {

	// class data
	private String firstName;
	private String middleName;
	private String lastName;
	
	private String address;
	private String city;
	private String state;
	private String zip;
	
	private String phoneNumber;
	private String emergencyContact;
	private String emergencyPhone;

	
	// No argument constructor
	public Patient() {

	}
	
	// Constructor with patient name
	public Patient(String first, String middle, String last) {
	    firstName = first;
	    middleName = middle;
	    lastName = last;
	}
	
	//Constructor for all attributes
	public Patient(String first, String middle, String last, String _address, String _city, String _state, String z, 
			String phoneNum, String emrgC, String emrgP) {

		firstName = first;
		middleName = middle;
		lastName = last;
		address = _address;
		city = _city;
		state = _state;
		zip = z;
		phoneNumber = phoneNum;
		emergencyContact = emrgC;
		emergencyPhone = emrgP;
 
}
	
	

	// ToString method
	public String toString() {
	    return "Patient full name: " + buildFullName() + "\nPatient address: " + buildAddress() + "\nPatient phone: " + phoneNumber 
	    		+ "\nPatient emergency contact: " + buildEmergencyContact();
	}
	
	
	
	
	
	// Setters
	public void setFirst(String first) {
		firstName = first;
	}

	public void setMid(String mid) {
		middleName = mid;
	}

	public void setLast(String last) {
		lastName = last;
	}

	public void setAddress(String _address) {
		address = _address;
	}

	public void setCity(String _city) {
		city = _city;
	}

	public void setState(String _state) {
		state = _state;
	}

	public void setPhone(String phone) {
		phoneNumber = phone;
	}

	public void setEmrgC(String emrgC) {
		emergencyContact = emrgC;
	}

	public void setEmrgP(String emrgP) {
		emergencyPhone = emrgP;
	}

	public void setZip(String z) {
		zip = z;
	}

	
	
	
	// Getters
	public String getFirst() {
		return firstName;
	}

	public String getMid() {

		return middleName;
	}

	public String getLast() {

		return lastName;
	}

	public String getAddress() {

		return address;
	}

	public String getCity() {

		return city;
	}

	public String getState() {

		return state;
	}

	public String getPhone() {

		return phoneNumber;
	}

	public String getEmrgC() {

		return emergencyContact;
	}

	public String getEmrgP() {

		return emergencyPhone;
	}

	public String getZip() {

		return zip;
	}

	public String getLastFirstMiddle() {
	    return lastName + ", " + firstName + " " + middleName;
	}

	public String getContactSummary() {
	    return "Name: " + buildFullName() + "\nAddress: " + buildAddress() + "\nPhone Number: " + phoneNumber 
	    		+ "\nEmergency Contact: " + buildEmergencyContact();
	}

	
	
	

	// Additional Methods
	public String buildFullName() {

		return  firstName + " " + middleName + " " + lastName;
	}

	public String buildAddress() {

		return address + ", " + city + ", " + state + ", " + zip;
	}

	public String buildEmergencyContact() {

		return  emergencyContact + " " + emergencyPhone;
	}
	
	public void updateAddress(String street, String _city, String _state, String _zip) {
	    address = street;
	    city = _city;
	    state = _state;
	    zip = _zip;
	}

	
	
	// Validation methods
	public boolean isValidPhoneNumber() {
	    if (phoneNumber.length() != 12) {
	        return false;
	    }

	    if (phoneNumber.charAt(3) != '-' || phoneNumber.charAt(7) != '-') {
	        return false;
	    }

	    for (int i = 0; i < phoneNumber.length(); i++) {
	        if (i == 3 || i == 7) {
	            continue;
	        }

	        if (!Character.isDigit(phoneNumber.charAt(i))) {
	            return false;
	        }
	    }

	    return true;
	}

	public boolean isValidEmergencyPhoneNumber() {
	    if (emergencyPhone.length() != 12) {
	        return false;
	    }

	    if (emergencyPhone.charAt(3) != '-' || emergencyPhone.charAt(7) != '-') {
	        return false;
	    }

	    for (int i = 0; i < emergencyPhone.length(); i++) {
	        if (i == 3 || i == 7) {
	            continue;
	        }

	        if (!Character.isDigit(emergencyPhone.charAt(i))) {
	            return false;
	        }
	    }

	    return true;
	}

	public boolean hasSameCityState(String _city, String _state) {
	    return _city.equalsIgnoreCase(city) && _state.equalsIgnoreCase(state);
	}

}
