package com.ExceptionHandling;

public class Testdemo2 {

	public static void main(String[] args) {
	try {
		int totalmarks = 0;
		int count = 0;
		int arr[] = {90,98,100};
		
		for(int n:arr) {
			totalmarks += n;
		}
		int avg = totalmarks/count;
		System.out.println(avg);
		
		{
			
		}
	
	}
	
	catch(ArithmeticException e) {
		System.out.println("Arithmetic Exception");
	}
	
	try {
		int marks[] = {90,98,45,33,66,54};
		
		System.out.println(marks[6]);
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("ArrayIndexOutOfBoundsException");
	}
	
	try {
		String username = "vinod";
		
System.out.println(username.charAt(5));
		
	}catch(StringIndexOutOfBoundsException e) {
		System.out.println("StringIndexOutOfBoundsException");
	}
	
	
	try {
		String student = null;
		System.out.println(student.length());
	}
	catch(NullPointerException e) {
		System.out.println("NullPointerException");
		
	}
    try {
        String marks = "Hello";

        int studentMarks = Integer.parseInt(marks);

        System.out.println("Student Marks: " + studentMarks);
    } catch (NumberFormatException e) {
        System.out.println("Exception: Please enter an integer.");
    }
	
	
		
		
	}

}
