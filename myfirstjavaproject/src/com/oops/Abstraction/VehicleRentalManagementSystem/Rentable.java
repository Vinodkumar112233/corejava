package com.oops.Abstraction.VehicleRentalManagementSystem;

public interface Rentable {
	
	void calculateRent(int days,double rentPerDay);
	void bookVehicle();
	void returnVehicle();
	
	
	

}
