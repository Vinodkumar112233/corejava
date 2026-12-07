package com.oops.Abstraction.VehicleRentalManagementSystem;

public class DriverClass {

	public static void main(String[] args) {
		System.out.println("===== VEHICLE RENTAL SYSTEM =====");
		
		System.out.println("----------Bike-----------");
		Vehicle bike = new Bike(); 
		bike.vehicleId = 11;
		bike.vehicleName = "Honda";
		bike.vehicleNumber = "AP2020248";
		Rentable b = new Bike();
		b.calculateRent(5, 2000);
		b.bookVehicle();
		b.returnVehicle();
		
		System.out.println("                            ");
		System.out.println("                             ");
		System.out.println("                             ");
		System.out.println("-------------Car----------------");
		Vehicle car = new Car(); 
		car.vehicleId = 22;
		car.vehicleName = "Hyundai";
		car.vehicleNumber = "AP2068594";
		Rentable c = new Car();
		c.calculateRent(3, 5000);
		c.bookVehicle();
		c.returnVehicle();

	}

}
