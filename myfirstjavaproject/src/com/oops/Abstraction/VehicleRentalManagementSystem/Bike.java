package com.oops.Abstraction.VehicleRentalManagementSystem;

import java.util.Scanner;

public class Bike extends Vehicle implements Rentable {
	static Scanner sc = new Scanner(System.in);

	@Override
	public void bookVehicle() {
		if (AvailabilityStatus) {
			System.out.println("Your Bike is Booked Successfully !!");
			AvailabilityStatus = false;
		}else {
			System.out.println("Vehilcle is Already Booked ! Try With Another Vehicle..");
		}
		

	}

	@Override
	public void returnVehicle() {
		System.out.println("Bike is Returned to Rental Store Room");
		AvailabilityStatus = true;;

	}

	@Override
	public void calculateRent(int days, double rentPerDay) {
		System.out.println("Total Rent : " + (days * rentPerDay));
	}

}
