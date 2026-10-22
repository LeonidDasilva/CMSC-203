/**
 * The Property class will create a property object. The property objects will be stored within the ManagmentCompany class.
 * 
 * String fields: propertyName, city, & owner
 * Double field: rentAmount
 * 
 * Constructors: One no-argument constructor, one parameterized constructor, & one copy constructor
 * 
 * @author Leonid Dasilva
 * 
 * @version 10/15/26
 */


public class Property {

	private String propertyName;
	private String city;
	private String owner;

	private double rentAmount;


	// Constructors: 
	/**
	 * No-argument constructor
	 */
	public Property() {	
	}
	/**
	 *  Parameterized Constructor
	 *  
	 * @param name Parameter that will be used to set the propertyName field in constructed object.
	 * @param _city Parameter that will be used to set city field in constructed object.
	 * @param _owner Parameter that will be used to set owner field in constructed object.
	 * @param rent Parameter that will be used to set rentAmount field in constructed object.
	 */
	public Property(String name, String _city, double rent, String _owner) {
		propertyName = name;
		city = _city;
		owner = _owner;
		rentAmount = rent;
	}
	/**
	 * Copy Constructor
	 * 
	 * @param other The Property object to copy.
	 */
	public Property(Property other) {
		this.propertyName = other.propertyName;
		this.city = other.city;
		this.owner = other.owner;
		this.rentAmount = other.rentAmount;
	}


	//toString
	/**
	 *  toString method that will display formatted class data.
	 */
	@Override
	public String toString() {
		return "Property Name: " + propertyName + ", City: " + city + ", Owner: " + owner + ", Rent Amount: " + rentAmount;
	}


	//Setters
	/**
	 * Setter for propertyName field.
	 * 
	 * @param name Parameter used to set propertyName field.
	 */
	public void setPropertyName(String name) {
		propertyName = name;
	}
	/**
	 * Setter for city field.
	 * 
	 * @param _city Parameter used to set city field.
	 */
	public void setCity(String _city) {
		city = _city;
	}
	/**
	 * Setter for owner field.
	 * 
	 * @param _owner Parameter used to set owner field.
	 */
	public void setOwner(String _owner) {
		owner = _owner;
	}
	/**
	 * Setter for rentAmount field.
	 * 
	 * @param rent Parameter used to set rentAmount field.
	 */
	public void setRentAmount(double rent) {
		rentAmount = rent;
	}

	//Getters
	/**
	 * Getter for propertyName field.
	 * 
	 * @return
	 */
	public String getPropertyName() {
		return propertyName;
	}
	/**
	 * Getter for city field.
	 * 
	 * @return
	 */
	public String getCity() {
		return city;
	}
	/**
	 * Getter for owner field.
	 * 
	 * @return
	 */
	public String getOwner() {
		return owner;
	}
	/**
	 * Getter for rentAmount field.
	 * 
	 * @return
	 */
	public double getRentAmount() {
		return rentAmount;
	}


}
