package com.Collections;
//Find the maximum element.
// Find the minimum element.
import java.util.ArrayList;
import java.util.List;

public class TestListDemo3 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(55);
		a.add(45);
		a.add(99);
		a.add(998);
		
		
		a.sort(null);
		System.out.println(a);
		int last = a.size()-1;
		System.out.println("Maximum : "+ a.get(last));
		System.out.println("Minimum: "+ a.get(0));
	}

}
