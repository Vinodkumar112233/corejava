package com.ExceptionHandling;

import java.util.Scanner;

public class Testdemo12 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Voter ID: ");
		
		int voterID = sc.nextInt();
		
		int count  =0;
		
		if(voterID == 0) {
			count = 0;
			
		}else {
			while(voterID != 0) {
				voterID /= 10;
				count ++;
			}
		}
		
	 if(count == 6) {
		 System.out.println("Enter Name: ");
		 String name = sc.next();
		 
		 if(name.isEmpty()) {
			    throw new NullPointerException();
			}
			 
		 else {
			 System.out.println("Enter the Age : ");
			 int age = sc.nextInt();
			 
			 if(age>18) {
				 System.out.println("Your Vote Is Captured Successfully !!");
				 
			 }else {
				 throw new MinimumAgeException();
			 }
		 }
		 
		 
		
	 }else {
		 throw new InvalidVoteIDException();
	 }
		
	}

}
