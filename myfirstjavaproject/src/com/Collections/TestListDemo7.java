package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo7 {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		a.add(1);
		a.add(55);
		a.add(-45);
		a.add(-99);
		a.add(998);
		a.add(0);
		
		a.sort(null);
		System.out.println(a);
		
		int last = a.size()-1;
		
		System.out.println("Second Largest: "+(a.get(last-1)));
		System.out.println("Second Smallest : "+(a.get(1)));
		
	}

}
