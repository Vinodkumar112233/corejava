package com.oops.Abstraction.VehicleRentalManagementSystem;

public class Vehicle {

	int vehicleId;
	String vehicleName;
	String vehicleNumber;
	

	boolean AvailabilityStatus = true;

	void displayVehicleDetails() {
		System.out.println("Vehicle Id: " + vehicleId);
		System.out.println("Vehicle Name: " + vehicleName);
		System.out.println("Vehicle Number: " + vehicleNumber);
		System.out.println("Vehicle Availability Status: " + AvailabilityStatus);
	}

}
