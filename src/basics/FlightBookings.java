package basics;

import java.util.Scanner;

public class FlightBookings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  String source;
	        String destination;
	        byte noOfPassengers;

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Please enter the Flight Booking details: ");

	        System.out.println("Enter the source, destination and number of passengers");

	        source = sc.next();
	        destination = sc.next();
	        noOfPassengers = sc.nextByte();

	        // Declaring String array to store passenger names
	        String[] passengerNames = new String[noOfPassengers];
	        byte[] passengerAge = new byte[noOfPassengers];
	        
	        System.out.println("Enter the " + noOfPassengers + " passenger names" + " and  age");

	     // Accept the passenger names using for loop
	     for (byte i = 0; i < passengerNames.length; i++) {

	         passengerNames[i] = sc.next();
	         passengerAge[i] = sc.nextByte();

	     }
	     
	     System.out.println("Following passengers are travelling from " + source + " to " + destination);

	  // Displaying the passenger names using enhanced for loop
//	  for (String name : passengerNames) {
//
//	      System.out.println("Passenger name: " + name);
//
//	  }
	     
	     for(byte i = 0; i < noOfPassengers;i++) {
	    	 System.out.println("Passenger Name :" + passengerNames[i] + ", Age" + passengerAge[i]);
	     }
		
		
	}

}
