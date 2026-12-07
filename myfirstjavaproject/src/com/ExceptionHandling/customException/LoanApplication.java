package com.ExceptionHandling.customException;

import java.util.Scanner;

public class LoanApplication {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("Enter age: ");
		int age = sc.nextInt();
		System.out.println("Enter Your cibil score: ");
		int cibilScore = sc.nextInt();
		System.out.println("Enter your salary: ");
		double salary = sc.nextDouble();
		
		
		LoanApplication l = new LoanApplication();
		
		l.checkEligibility(age,cibilScore,salary);

	}
	
	void checkEligibility(int age, int cibilScore, double salary) {

	    try {

	        if(age <= 21) {
	            throw new AgeEligibilityException();
	        }

	        if(cibilScore <= 700 || cibilScore >= 900) {
	            throw new LowcibilException();
	        }

	        if(salary <= 100000) {
	            throw new LoanEligibilityException();
	        }

	        System.out.println("Your Loan Application Submitted Successfully !!");

	    }
	    catch(AgeEligibilityException e) {
	        System.out.println(e);
	    }
	    catch(LowcibilException e) {
	        System.out.println(e);
	    }
	    catch(LoanEligibilityException e) {
	        System.out.println(e);
	    }
	}
	}
