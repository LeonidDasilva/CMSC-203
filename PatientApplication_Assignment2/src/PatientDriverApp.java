/*
 * Class: CMSC203 
 * Instructor: Prof. Eivazi
 * Description: This project implements three related classes: Patient, Procedure, and  PatientDriverApp.
 * This class will be the driver and will use the Patient & Procedure classes to display all the relevant information.
 * Due: 09//2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment 
  independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Leonid Dasilva
*/

import java.util.Scanner;



public class PatientDriverApp {
	
	
	public static void main(String[] args) {

		// Scanner
	    Scanner sc = new Scanner(System.in);

	    // Class objects
	    Patient myPatient = inputPatient(sc);

	    Procedure p1 = createProcedure1();
	    Procedure p2 = createProcedure2();
	    Procedure p3 = createProcedure3();

	    
	    
	    System.out.println();

	    System.out.println("Patient Information");
	    System.out.println("-------------------");
	    displayPatient(myPatient);

	    System.out.println();

	    displayProcedureTable(p1, p2, p3);

	    System.out.println();

	    displaySummary(p1, p2, p3);

	    System.out.println();

	    System.out.println("The program was developed by a Student:  Leonid Dasilva 09/28/26");

	    sc.close();
	}
	
	//method to count number of expensive procedures
	public static int countExpensiveProcedures(Procedure p1, Procedure p2, Procedure p3) {

	    int count = 0;

	    if (p1.isExpensiveProcedure()) {
	        count++;
	    }

	    if (p2.isExpensiveProcedure()) {
	        count++;
	    }

	    if (p3.isExpensiveProcedure()) {
	        count++;
	    }

	    return count;
	}

	
	
	public static Patient inputPatient(Scanner sc) {

	    Patient myPatient = new Patient();

	    System.out.print("Enter first name: ");
	    myPatient.setFirst(sc.next());

	    System.out.print("Enter middle name: ");
	    myPatient.setMid(sc.next());

	    System.out.print("Enter last name: ");
	    myPatient.setLast(sc.next());

	    sc.nextLine();

	    System.out.print("Enter street address: ");
	    myPatient.setAddress(sc.nextLine());

	    System.out.print("Enter city: ");
	    myPatient.setCity(sc.nextLine());

	    System.out.print("Enter state: ");
	    myPatient.setState(sc.nextLine());

	    System.out.print("Enter zip: ");
	    myPatient.setZip(sc.nextLine());

	    System.out.print("Enter phone number (###-###-####): ");
	    myPatient.setPhone(sc.nextLine());

	    System.out.print("Enter emergency contact name: ");
	    myPatient.setEmrgC(sc.nextLine());

	    System.out.print("Enter emergency contact phone (###-###-####): ");
	    myPatient.setEmrgP(sc.nextLine());

	    return myPatient;
	}

	
	
	
	// Procedure Methods
	 static Procedure createProcedure1() {
			Procedure p1 = new Procedure();
			p1.setProcedureName("Physical Exam");
			p1.setDate("07/20/2026");
			p1.setPractitionerName("Dr. Irvine");
			p1.setCharge(250.00);
			
			return p1;
	}

	 static Procedure createProcedure2() {
		 	Procedure p2 = new Procedure("X-ray", "07/20/2026");
		 	p2.setPractitionerName("Dr. Jamison");
		 	p2.setCharge(550.43);

		 	return p2;
	}

	 static Procedure createProcedure3() {
			Procedure p3 = new Procedure("Blood Test", "07/20/2026", "Dr. Smith", 1400.75);

			return p3;
	}

	
	
	
	// Display methods
	 public static void displayPatient(Patient patientObj) {
		    System.out.println("Name: " + patientObj.buildFullName());
		    System.out.println("Address: " + patientObj.buildAddress());
		    System.out.println("Phone Number: " + patientObj.getPhone());
		    System.out.println("Emergency Contact: " + patientObj.buildEmergencyContact());
		    System.out.println("Phone Valid: " + patientObj.isValidPhoneNumber());
		    System.out.println("Emergency Phone Valid: " + patientObj.isValidEmergencyPhoneNumber());
		}

	 public static void displayProcedure(Procedure procedure) {
		    System.out.println(procedure);
		}

	 public static void displayProcedureTable(Procedure p1, Procedure p2, Procedure p3) {

		    System.out.printf("%s %12s %15s %12s %10s%n",
		            "Procedure", "Date", "Practitioner", "Charge", "Category");

		    System.out.println("------------------------------------------------------------------------");

		    System.out.printf("%s %12s %15s %12s %10s%n", p1.getProcedureName(), p1.getDate(), 
		    		p1.getPractitionerName(), p1.getFormattedCharge(), p1.getChargeCategory());

		    System.out.printf("%s %12s %15s %12s %10s%n", p2.getProcedureName(), p2.getDate(),
		            p2.getPractitionerName(), p2.getFormattedCharge(), p2.getChargeCategory());

		    System.out.printf("%s %12s %15s %12s %10s%n", p3.getProcedureName(), p3.getDate(), 
		    		p3.getPractitionerName(), p3.getFormattedCharge(), p3.getChargeCategory());
		}
	 
	 public static void displaySummary(Procedure p1, Procedure p2, Procedure p3) {

		    System.out.printf("Total Charges: $%,.2f%n", calculateTotalCharges(p1, p2, p3));
		    System.out.printf("Average Charge: $%,.2f%n", calculateAverageCharge(p1, p2, p3));
		    
		    Procedure highest = findHighestChargeProcedure(p1, p2, p3);
		    
		    System.out.println("Highest Charge Procedure: " + highest.getProcedureName());
		    System.out.println("Number of Expensive Procedures: " + countExpensiveProcedures(p1, p2, p3));
		}

	
	
	
	// Charge calculation methods
	public static double calculateTotalCharges(Procedure _p1, Procedure _p2, Procedure _p3) {
		double totalCharge = _p1.getCharges() + _p2.getCharges() + _p3.getCharges();
		
		return totalCharge;
	}

	public static double calculateAverageCharge(Procedure _p1, Procedure _p2, Procedure _p3) { 
		double avg = (_p1.getCharges() + _p2.getCharges() + _p3.getCharges()) / 3;
		
		return avg;
	}

	public static Procedure findHighestChargeProcedure(Procedure p1, Procedure p2, Procedure p3) {

	    Procedure highest = p1;

	    if (p2.getCharges() > highest.getCharges()) {
	    	
	        highest = p2;
	    }

	    if (p3.getCharges() > highest.getCharges()) {
	    	
	        highest = p3;
	    }

	    return highest;
	}

}