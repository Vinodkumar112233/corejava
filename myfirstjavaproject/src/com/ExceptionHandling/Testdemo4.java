package com.ExceptionHandling;

public class Testdemo4 {

	public static void main(String[] args) {
		
		
		try {
			String name = null;
			System.out.println(name.length());
		}catch(NullPointerException e) {
			System.out.println("NullPointerException");
		}
		
		try {
			int[] arr = {1,2,3,4,5};
			
			System.out.println(arr[5]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException");
			
		}try {
			Object obj = "java";
			Integer num = (Integer)obj;
		}
		catch(ClassCastException e) {
			System.out.println("ClassCastException");
		}
		
		
		
		
		
		

	}

}
