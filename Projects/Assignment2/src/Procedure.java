/*
 * This class will get the information on the procedure
 * 
 * important functions of this class:
 * Collect information on the procedure and the practitioner
 * Determine the discount and whether the procedure is expensive
 * 
 */



public class Procedure {

	// Class data
	private String procedureName;
	private String date;
	private String practitionerName;

	private double charges;

	
	
	
	// CONSTRUCTORS

	// No argument constructor
	public Procedure() {

	}

	// Two argument constructor
	public Procedure(String _procedureName, String _date) {

		procedureName = _procedureName;
		date = _date;
	}

	// Four argument constructor
	public Procedure(String _procedureName, String _date, String practitioner, double _charges) {

		procedureName = _procedureName;
		date = _date;
		practitionerName = practitioner;
		charges = _charges;
	}

	
	
	
	@Override
	public String toString() {
	    return "Procedure name: " + procedureName + ", Procedure Date: " + date + ", Practitioner name: " 
	    		+ practitionerName + ", Charges: " + charges;
	}
	
	
	
	// Setters
	public void setProcedureName(String procedure) {
		procedureName = procedure;
	}

	public void setDate(String _date) {
		date = _date;
	}

	public void setPractitionerName(String practitioner) {
		practitionerName = practitioner;
	}

	public void setCharge(double _charges) {
		charges = _charges;
	}

	
	
	
	// Getters
	public String getProcedureName() {
		return procedureName;
	}

	public String getDate() {
		return date;
	}

	public String getPractitionerName() {
		return practitionerName;
	}

	public double getCharges() {
		return charges;
	}

	
	
	// Additional Methods
	public boolean isExpensiveProcedure() {
	    return charges >= 1000.00;
	}

	public void applyDiscount(double percent) {
		
	    if (percent >= 0 && percent <= 100) {
	    	
	        charges = charges - (charges * percent / 100);
	    }
	    
	}

	public String getChargeCategory() {

	    if (charges < 500) {
	    	
	        return "Low";
	    }
	    else if (charges < 1000) {
	    	
	        return "Medium";
	    }
	    else {
	    	
	        return "High";
	    }
	}

	public boolean isPerformedBy(String practitionerName) {
		
	    return this.practitionerName.equalsIgnoreCase(practitionerName);
	}

	public String getFormattedCharge() {
	    return "$" + charges;
	}

}
