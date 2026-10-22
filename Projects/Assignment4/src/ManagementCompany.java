/**
 * The ManagmentCompany class will use aggregation to hold an array of Property objects. 
 * 
 * String fields: name & taxId
 * 
 * Integer fields: propertyCount, size, & MAX_PROPERTIES
 * 
 * Array field: properties
 * 
 * @author Leonid Dasilva
 * 
 * @version 10/15/26
 */


import java.util.Arrays;


public class ManagementCompany {

	private String name;
	private String taxId;

	private int propertyCount = 0;

	public static final int MAX_PROPERTIES = 5;
	private Property[] properties = new Property[MAX_PROPERTIES];


	//Constructors
	/**
	 * No-argument Constructor
	 */
	public ManagementCompany() {
	}
	/**
	 * Parameterized Constructor
	 * 
	 * @param _name Parameter used to set the name field of a ManagementCompany object.
	 * @param _taxId Parameter used to set the taxId field of a ManagementCompany object.
	 */
	public ManagementCompany(String _name, String _taxId) {
		name = _name;
		taxId = _taxId;
	}
	/**
	 * Copy Constructor
	 * 
	 * @param other Object to be copied
	 */
	public ManagementCompany(ManagementCompany other) {
		name = other.name;
		taxId = other.taxId;
		propertyCount = other.propertyCount;

		properties = new Property[ManagementCompany.MAX_PROPERTIES];

		for (int i = 0; i < propertyCount; i++) {
			Property p = other.properties[i];

			properties[i] = new Property(p.getPropertyName(), p.getCity(), p.getRentAmount(), p.getOwner());
		}
	}


	/**
	 * Adds a Property object to the properties array and returns the index it is located at. 
	 * If the array is full the method will print out an error stating that the array is full.
	 * 
	 * @param p This parameter represents the Property object to be added to the array.
	 * @return
	 */
	public int addProperty(Property p) {
		if (isFull()) {
			System.out.println("Error: Cannot add, properties array is full.");
			return -1;

		}

		properties[propertyCount] = p;
		propertyCount++;

		return propertyCount - 1;
	}
	/**
	 * This method is used to compare tracked size of the properties array to the total capacity.
	 * 
	 * @return
	 */
	public boolean isFull() {
		return propertyCount == MAX_PROPERTIES;
	}


	/**
	 * Traverses properties array to return the sum of all Property rents.
	 * 
	 * @return
	 */
	public double totalRent() {
		double total = 0.0;

		for (int i = 0; i < propertyCount; i++) {
			total += properties[i].getRentAmount();
		}

		return total;
	}

	/**
	 * Return the total amount of Property objects within the properties array.
	 * 
	 * @return
	 */
	public int getPropertyCount() {
		return propertyCount;
	}

	/**
	 * toString method to return formatted class data.
	 */
	@Override
	public String toString() {
		return "name: " + name + ", TaxId: " + taxId + ", PropertyCount: " + propertyCount + "\nProperties: " + Arrays.toString(properties);
	}


	// Getters
	/**
	 * Getter for name field.
	 * @return
	 */
	public String getName() {
		return name;
	}
	/**
	 * Getter for taxId field.
	 * 
	 * @return
	 */
	public String getTaxId() {
		return taxId;
	}
	/**
	 * Getter for property at an index.
	 * 
	 * @param index Parameter determines the index that is checked
	 * @return
	 */
	public Property getProperty(int index) {
		if ((index < 0) || (index >= propertyCount)) {
			return null;
		}

		return properties[index];
	}


}
