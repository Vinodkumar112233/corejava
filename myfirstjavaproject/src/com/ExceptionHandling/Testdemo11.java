package com.ExceptionHandling;

import java.util.Scanner;

public class Testdemo11 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Online Bus Ticket Booking !!");
		System.out.println("Enter Your Age: ");
		int age = sc.nextInt();
		
		if(age>0) {
			System.out.println("Enter Paying Amount");
			double money = sc.nextDouble();
			
			if(money>0) {
				System.out.println("Thank U Your Ticket is Booked !!");
			}else {
				throw new InvalidMoneyException("Money IS Invalid");
			}
			
		}else {
			throw new InvalidAgeException("Age is Less");
		}
		
	}

}
