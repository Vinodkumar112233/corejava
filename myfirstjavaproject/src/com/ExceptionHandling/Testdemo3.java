package com.ExceptionHandling;

public class Testdemo3 {

	public static void main(String[] args) {
		System.out.println(method());
		
	}
	static int method() {
		try {
			System.out.println("in try");
			System.out.println(3/0);
			return 111;
			
		}catch(Exception e) {
			System.out.println("in catch");
			return 222;
		}finally {
			return 333;
		}
	}
}
