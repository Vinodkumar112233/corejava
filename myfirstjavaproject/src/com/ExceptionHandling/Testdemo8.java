package com.ExceptionHandling;

import java.util.Scanner;

// Customized Exception ....

public class Testdemo8 {

	public static void main(String[] args) throws AmayakException {
		
		Scanner sc = new Scanner(System.in);
		
		int age = sc.nextInt();
		
		
		
		if(age>18) {
			System.out.println("Congratulations Your Eligible for Voting!!");
		}else {
			throw new AmayakException("Babu Chitti niku time undho raa");
		}
		
		

	}

}
