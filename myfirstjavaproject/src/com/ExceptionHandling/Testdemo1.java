package com.ExceptionHandling;

public class Testdemo1 {

	public static void main(String[] args) {
		try {
			System.out.println("Hello");

			System.out.println(20 / 0.0);
			System.out.println(0 / 0.0);
//			System.out.println(0/0);
//			System.out.println(2.0/0);
			System.out.println(5.0/0);

		} catch (Exception e) {
			System.out.println("Vinod");

		}

		finally {
			System.out.println("How r U");
		}
	}

}
