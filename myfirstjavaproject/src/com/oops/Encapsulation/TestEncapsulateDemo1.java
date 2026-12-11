package com.oops.Encapsulation;

public class TestEncapsulateDemo1 {

	public static void main(String[] args) {
		
		Employee v= new Employee();
		v.setEmpId(12);
		v.setEmpName("vinod");
		v.setSalary(30000);
		
		System.out.println(v.getEmpId());
		System.out.println(v.getEmpName());
		System.out.println(v.getSalary());
		
		

	}

}
